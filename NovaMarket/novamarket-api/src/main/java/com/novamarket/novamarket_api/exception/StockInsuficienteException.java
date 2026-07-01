package com.novamarket.novamarket_api.exception;

public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(String nombreProducto, int solicitado, int disponible) {
        super(String.format(
            "Stock insuficiente para '%s': se solicitaron %d unidades pero solo hay %d disponibles",
            nombreProducto, solicitado, disponible));
    }
}