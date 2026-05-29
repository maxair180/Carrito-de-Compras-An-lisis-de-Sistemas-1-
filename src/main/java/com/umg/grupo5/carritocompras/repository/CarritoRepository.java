package com.umg.grupo5.carritocompras.repository;

import com.umg.grupo5.carritocompras.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Long> {
}