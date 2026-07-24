package com.curso.productos.config;

import com.curso.productos.entity.Producto;
import com.curso.productos.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatosIniciales(ProductoRepository productoRepository) {
        return args -> {
            productoRepository.save(new Producto(
                    "Notebook Dell Inspiron",
                    "Notebook con 16 GB de RAM y SSD de 512 GB",
                    new BigDecimal("850000.00"),
                    10
            ));

            productoRepository.save(new Producto(
                    "Mouse inalámbrico",
                    "Mouse óptico con conexión USB",
                    new BigDecimal("25000.00"),
                    25
            ));
        };
    }
}
