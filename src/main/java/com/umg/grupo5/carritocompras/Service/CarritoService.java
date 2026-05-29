package com.umg.grupo5.carritocompras.Service;

import com.umg.grupo5.carritocompras.dto.AgregarProductoDTO;
import com.umg.grupo5.carritocompras.dto.CarritoDTO;
import com.umg.grupo5.carritocompras.dto.ItemCarritoDTO;
import com.umg.grupo5.carritocompras.model.Carrito;
import com.umg.grupo5.carritocompras.model.ItemCarrito;
import com.umg.grupo5.carritocompras.model.Producto;
import com.umg.grupo5.carritocompras.repository.CarritoRepository;
import com.umg.grupo5.carritocompras.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepo;

    @Autowired
    private ProductoRepository productoRepo;

    // Método principal: Agregar producto al carrito (Lógica página 3 y 4 del PDF)
    public Carrito agregarProducto(AgregarProductoDTO dto) {
        // 1. Buscar el carrito
        Carrito carrito = carritoRepo.findById(dto.getCarritoId())
                .orElseThrow(() -> new RuntimeException("Error: Carrito no encontrado"));

        // 2. Buscar el producto
        Producto producto = productoRepo.findById(dto.getProductoId())
                .orElseThrow(() -> new RuntimeException("Error: Producto no encontrado"));

        // 3. Validar stock antes de agregar
        if (producto.getStock() < dto.getCantidad()) {
            throw new RuntimeException("Error: Stock insuficiente para el producto " + producto.getNombre());
        }

        // 4. Crear el Item de la compra
        ItemCarrito nuevoItem = new ItemCarrito();
        nuevoItem.setCarrito(carrito);
        nuevoItem.setProducto(producto);
        nuevoItem.setCantidad(dto.getCantidad());
        nuevoItem.setPrecioUnitario(producto.getPrecio());

        // 5. Vincular item al carrito y guardar
        if (carrito.getItems() == null) {
            carrito.setItems(new ArrayList<>());
        }
        carrito.getItems().add(nuevoItem);

        // 6. Persistir cambios en la base de datos
        return carritoRepo.save(carrito);
    }

    // Método para obtener el carrito formateado como DTO
    public CarritoDTO obtenerCarritoDTO(Long id) {
        Carrito carrito = carritoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));

        CarritoDTO dto = new CarritoDTO();
        dto.setId(carrito.getId());
        dto.setTotal(carrito.calcularTotal());

        // Convertimos los modelos internos a DTOs simples para la respuesta JSON
        List<ItemCarritoDTO> itemDtos = carrito.getItems().stream().map(item ->
                new ItemCarritoDTO(
                        item.getProducto().getNombre(),
                        item.getCantidad(),
                        item.calcularSubtotal()
                )
        ).collect(Collectors.toList());

        dto.setItems(itemDtos);
        return dto;
    }
}