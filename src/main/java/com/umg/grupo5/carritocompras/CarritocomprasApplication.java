package com.umg.grupo5.carritocompras;

import com.umg.grupo5.carritocompras.model.Carrito;
import com.umg.grupo5.carritocompras.model.Producto;
import com.umg.grupo5.carritocompras.repository.CarritoRepository;
import com.umg.grupo5.carritocompras.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDateTime;

@SpringBootApplication
public class CarritocomprasApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarritocomprasApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(ProductoRepository pRepo, CarritoRepository cRepo) {
		return args -> {
			// Creamos un producto de prueba
			Producto p1 = new Producto();
			p1.setNombre("Laptop Gamer");
			p1.setPrecio(1500.00);
			p1.setStock(10);
			pRepo.save(p1);

			// Producto 2 (NUEVO)
			Producto p2 = new Producto();
			p2.setNombre("Mouse Óptico");
			p2.setPrecio(25.50);
			p2.setStock(50);
			pRepo.save(p2);

			// Producto 3 (NUEVO)
			Producto p3 = new Producto();
			p3.setNombre("Monitor 24 pulgadas");
			p3.setPrecio(200.00);
			p3.setStock(15);
			pRepo.save(p3);

			// Creamos el carrito ID: 1
			Carrito c1 = new Carrito();
			c1.setFechaCreacion(LocalDateTime.now());
			cRepo.save(c1);

			System.out.println("SISTEMA LISTO: Producto ID 1 y Carrito ID 1 creados.");
		};
	}
}