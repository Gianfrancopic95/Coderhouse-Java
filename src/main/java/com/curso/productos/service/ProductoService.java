package com.curso.productos.service;

import com.curso.productos.entity.Producto;
import com.curso.productos.exception.RecursoNoEncontradoException;
import com.curso.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Transactional(readOnly = true)
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("No se encontró el producto con ID " + id));
    }

    @Transactional(readOnly = true)
    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Transactional
    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    @Transactional
    public Producto actualizar(Long id, Producto datosActualizados) {
        Producto producto = buscarPorId(id);

        producto.setNombre(datosActualizados.getNombre());
        producto.setDescripcion(datosActualizados.getDescripcion());
        producto.setPrecio(datosActualizados.getPrecio());
        producto.setStock(datosActualizados.getStock());
        producto.setActivo(datosActualizados.getActivo());

        return productoRepository.save(producto);
    }

    @Transactional
    public void eliminar(Long id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }

    @Transactional
    public Producto aumentarStock(Long id, Integer cantidad) {
        Producto producto = buscarPorId(id);
        producto.aumentarStock(cantidad);
        return productoRepository.save(producto);
    }

    @Transactional
    public Producto disminuirStock(Long id, Integer cantidad) {
        Producto producto = buscarPorId(id);
        producto.disminuirStock(cantidad);
        return productoRepository.save(producto);
    }
}
