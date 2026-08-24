package com.baozi.store.dto;

import com.baozi.store.entity.Pedido;

public class PedidoResponse {

    private Long id;
    private Long clienteId;
    private Long produtoId;
    private Integer quantidade;

    public PedidoResponse() {}

    public static PedidoResponse from(Pedido pedido) {
        PedidoResponse response = new PedidoResponse();
        response.id = pedido.getId();
        response.clienteId = pedido.getCliente().getId();
        response.produtoId = pedido.getProduto().getId();
        response.quantidade = pedido.getQuantidade();
        return response;
    }

    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public Long getProdutoId() { return produtoId; }
    public Integer getQuantidade() { return quantidade; }
}
