package com.umg.grupo5.carritocompras.controller;

import com.umg.grupo5.carritocompras.dto.AgregarProductoDTO;
import com.umg.grupo5.carritocompras.dto.CarritoDTO;
import com.umg.grupo5.carritocompras.Service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    // Endpoint para agregar productos (POST /api/carrito/agregar)
    @PostMapping("/agregar")
    public ResponseEntity<CarritoDTO> agregarProducto(@RequestBody AgregarProductoDTO dto) {
        // Ejecuta la lógica del servicio
        carritoService.agregarProducto(dto);

        // Retorna el carrito actualizado transformado a DTO
        CarritoDTO carritoActualizado = carritoService.obtenerCarritoDTO(dto.getCarritoId());
        return ResponseEntity.ok(carritoActualizado);
    }

    // Endpoint para ver el carrito (GET /api/carrito/{id})
    @GetMapping("/{id}")
    public ResponseEntity<CarritoDTO> obtenerCarrito(@PathVariable Long id) {
        return ResponseEntity.ok(carritoService.obtenerCarritoDTO(id));
    }
}