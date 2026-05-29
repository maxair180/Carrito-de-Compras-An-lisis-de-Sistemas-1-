package com.umg.grupo5.carritocompras.controller;

import com.umg.grupo5.carritocompras.dto.PagoRequest;
import com.umg.grupo5.carritocompras.model.Orden;
import com.umg.grupo5.carritocompras.service.OrdenService;
import com.umg.grupo5.carritocompras.strategy.EstrategiaPago;
import com.umg.grupo5.carritocompras.strategy.PagoEfectivoStrategy;
import com.umg.grupo5.carritocompras.strategy.PagoTarjetaStrategy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*") // Permite que tu frontend conecte sin problemas de CORS
public class OrdenController {

    private final OrdenService ordenService;

    public OrdenController(OrdenService ordenService) {
        this.ordenService = ordenService;
    }

    @PostMapping("/procesar")
    public ResponseEntity<?> procesarOrdenYPago(@RequestBody PagoRequest request) {
        EstrategiaPago estrategia;

        // SELECCIÓN DINÁMICA DE LA ESTRATEGIA (Patrón Strategy)
        if ("TARJETA".equalsIgnoreCase(request.getMetodoPago())) {
            if (request.getNumeroTarjeta() == null || request.getNombreTitular() == null) {
                return ResponseEntity.badRequest().body("Error: Faltan datos de la tarjeta.");
            }
            estrategia = new PagoTarjetaStrategy(request.getNombreTitular(), request.getNumeroTarjeta());
            
        } else if ("EFECTIVO".equalsIgnoreCase(request.getMetodoPago())) {
            if (request.getNumeroBoleta() == null) {
                return ResponseEntity.badRequest().body("Error: Falta el número de boleta.");
            }
            estrategia = new PagoEfectivoStrategy(request.getNumeroBoleta());
            
        } else {
            return ResponseEntity.badRequest().body("Error: Método de pago no soportado (" + request.getMetodoPago() + ").");
        }

        try {
            // Se ejecuta la orden pasando la estrategia seleccionada
            Orden ordenProcesada = ordenService.generarYProcesarOrden(request.getCarritoId(), estrategia);
            return ResponseEntity.ok(ordenProcesada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}