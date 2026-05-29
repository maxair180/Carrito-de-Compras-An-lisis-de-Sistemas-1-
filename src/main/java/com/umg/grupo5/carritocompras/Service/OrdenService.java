package com.umg.grupo5.carritocompras.service;

import com.umg.grupo5.carritocompras.model.*;
import com.umg.grupo5.carritocompras.repository.*;
import com.umg.grupo5.carritocompras.strategy.EstrategiaPago;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class OrdenService {

    private final OrdenRepository ordenRepository;
    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    // Inyección de dependencias por constructor
    public OrdenService(OrdenRepository ordenRepository, 
                        CarritoRepository carritoRepository, 
                        ProductoRepository productoRepository) {
        this.ordenRepository = ordenRepository;
        this.carritoRepository = carritoRepository;
        this.productoRepository = productoRepository;
    }

    @Transactional
    public Orden generarYProcesarOrden(Long carritoId, EstrategiaPago estrategiaPago) {
        // 1. Buscar el carrito existente
        Carrito carrito = carritoRepository.findById(carritoId)
                .orElseThrow(() -> new RuntimeException("Error: El carrito con ID " + carritoId + " no existe."));

        if (carrito.getItems().isEmpty()) {
            throw new RuntimeException("Error: El carrito está vacío, no se puede generar una orden.");
        }

        // 2. Crear la nueva instancia de la Orden
        Orden nuevaOrden = new Orden();

        // 3. Traspasar los items del Carrito a la Orden y verificar el stock
        for (ItemCarrito itemCar : carrito.getItems()) {
            Producto producto = itemCar.getProducto();
            int cantidadSolicitada = itemCar.getCantidad();

            // Validación de Regla de Negocio (Stock)
            if (producto.getStock() < cantidadSolicitada) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre() + 
                                           ". Disponible: " + producto.getStock() + ", Solicitado: " + cantidadSolicitada);
            }

            // Restar las existencias del inventario (Garantiza integridad de datos)
            producto.setStock(producto.getStock() - cantidadSolicitada);
            productoRepository.save(producto);

            // Crear el item correspondiente de la orden fijando el precio del momento
            ItemOrden itemOrd = new ItemOrden(producto, cantidadSolicitada, producto.getPrecio());
            nuevaOrden.getItems().add(itemOrd);
        }

        // 4. Calcular el monto total acumulado de la orden
        nuevaOrden.calcularTotal();

        // 5. Guardar la orden inicialmente como PENDIENTE
        nuevaOrden = ordenRepository.save(nuevaOrden);

        // 6. EJECUTAR EL PATRÓN STRATEGY: Procesar el pago con la estrategia inyectada
        boolean pagoExitoso = estrategiaPago.procesarPago(nuevaOrden.getTotal());

        if (pagoExitoso) {
            nuevaOrden.setEstado("PAGADA");
            
            // Vaciar el carrito del usuario ya que la compra se concretó
            carrito.getItems().clear();
            carritoRepository.save(carrito);
        } else {
            nuevaOrden.setEstado("RECHAZADA");
            throw new RuntimeException("El pago no pudo ser procesado. La orden quedó en estado RECHAZADA.");
        }

        // 7. Retornar la orden finalizada y actualizada en la base de datos
        return ordenRepository.save(nuevaOrden);
    }
}