package com.novamarket.novamarket_api.service;

import com.novamarket.novamarket_api.dto.ProductoRequestDTO;
import com.novamarket.novamarket_api.exception.RecursoNoEncontradoException;
import com.novamarket.novamarket_api.model.Categoria;
import com.novamarket.novamarket_api.model.Producto;
import com.novamarket.novamarket_api.repository.CategoriaRepository;
import com.novamarket.novamarket_api.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Autowired
    public ProductoService(ProductoRepository productoRepository,
                           CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el producto con id " + id));
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public Producto crear(ProductoRequestDTO dto) {
        Categoria categoria = obtenerCategoria(dto.getCategoriaId());
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setCategoria(categoria);
        producto.setImagenUrl(dto.getImagenUrl());
        producto.setStock(dto.getStock());
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, ProductoRequestDTO dto) {
        Producto producto = buscarPorId(id);

        if (dto.getNombre() != null) producto.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) producto.setDescripcion(dto.getDescripcion());
        if (dto.getImagenUrl() != null) producto.setImagenUrl(dto.getImagenUrl());

        if (dto.getPrecio() != null) {
            if (dto.getPrecio() <= 0) throw new IllegalArgumentException("El precio debe ser mayor a cero");
            producto.setPrecio(dto.getPrecio());
        }
        if (dto.getStock() != null) {
            if (dto.getStock() < 0) throw new IllegalArgumentException("El stock no puede ser negativo");
            producto.setStock(dto.getStock());
        }
        if (dto.getCategoriaId() != null) {
            producto.setCategoria(obtenerCategoria(dto.getCategoriaId()));
        }

        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }

    private Categoria obtenerCategoria(Long categoriaId) {
        if (categoriaId == null) return null;
        return categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la categoría con id " + categoriaId));
    }
}