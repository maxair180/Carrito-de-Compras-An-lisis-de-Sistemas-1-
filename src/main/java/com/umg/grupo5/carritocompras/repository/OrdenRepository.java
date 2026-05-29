package com.umg.grupo5.carritocompras.repository;

import com.umg.grupo5.carritocompras.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Long> {
}