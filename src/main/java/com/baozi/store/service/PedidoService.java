package com.baozi.store.service;

import com.baozi.store.dto.PedidoRequest;
import com.baozi.store.entity.Cliente;
import com.baozi.store.entity.Pedido;
import com.baozi.store.entity.Produto;
import com.baozi.store.repository.PedidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteService clienteService,
                         ProdutoService produtoService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.produtoService = produtoService;
    }

    public Pedido criar(PedidoRequest request) {
        Cliente cliente = clienteService.buscarPorId(request.getClienteId());
        Produto produto = produtoService.buscarPorId(request.getProdutoId());
        Pedido pedido = new Pedido(cliente, produto, request.getQuantidade());
        return pedidoRepository.save(pedido);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido atualizar(Long id, PedidoRequest request) {
        Pedido pedido = buscarPorId(id);
        Cliente cliente = clienteService.buscarPorId(request.getClienteId());
        Produto produto = produtoService.buscarPorId(request.getProdutoId());
        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(request.getQuantidade());
        return pedidoRepository.save(pedido);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        pedidoRepository.deleteById(id);
    }
}
