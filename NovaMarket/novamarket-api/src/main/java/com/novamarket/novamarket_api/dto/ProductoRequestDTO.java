package com.novamarket.novamarket_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductoRequestDTO {
@NotBlank
private String nombre;

private String descripcion;

@NotNull
@Positive
private Double precio;

private Long categoriaId;

private String imagenUrl;

@NotNull
@PositiveOrZero
private Integer stock;

public String getNombre() {
    return nombre;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public String getDescripcion() {
    return descripcion;
}
public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
}
public Double getPrecio() {
    return precio;
}
public void setPrecio(Double precio) {
    this.precio = precio;
}
public Long getCategoriaId() {
    return categoriaId;
}
public void setCategoriaId(Long categoriaId) {
    this.categoriaId = categoriaId;
}
public String getImagenUrl() {
    return imagenUrl;
}
public void setImagenUrl(String imagenUrl) {
    this.imagenUrl = imagenUrl;
}
public Integer getStock() {
    return stock;
}
public void setStock(Integer stock) {
    this.stock = stock;
}
}

