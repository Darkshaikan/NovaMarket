package com.novamarket.novamarket_api.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import java.util.List;

public class PedidoRequestDTO {

    @NotNull
    private Long usuarioId;

    @NotEmpty(message = "El pedido debe tener al menos un producto")
    @Valid
    private List<ItemPedidoDTO> itemsPedido;

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public List<ItemPedidoDTO> getItemsPedido() { return itemsPedido; }
    public void setItemsPedido(List<ItemPedidoDTO> itemsPedido) { this.itemsPedido = itemsPedido; }
}