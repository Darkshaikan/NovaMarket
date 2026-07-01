package com.novamarket.novamarket_api.service;

import com.novamarket.novamarket_api.dto.ItemPedidoDTO;
import com.novamarket.novamarket_api.dto.PedidoRequestDTO;
import com.novamarket.novamarket_api.exception.RecursoNoEncontradoException;
import com.novamarket.novamarket_api.exception.StockInsuficienteException;
import com.novamarket.novamarket_api.model.EstadoPedido;
import com.novamarket.novamarket_api.model.LineaPedido;
import com.novamarket.novamarket_api.model.Pedido;
import com.novamarket.novamarket_api.model.Producto;
import com.novamarket.novamarket_api.repository.PedidoRepository;
import com.novamarket.novamarket_api.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    @Autowired
    public PedidoService(PedidoRepository pedidoRepository,
                         ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el pedido con id " + id));
    }

    public List<Pedido> buscarPorUsuario(Long usuarioId) {
        return pedidoRepository.findByUsuarioId(usuarioId);
    }

    @Transactional
    public Pedido crearPedido(PedidoRequestDTO dto) {

        // 1) Validar stock de todos los productos antes de tocar nada
        for (ItemPedidoDTO item : dto.getItemsPedido()) {
            Producto producto = obtenerProducto(item.getProductoId());
            if (!producto.tieneStockSuficiente(item.getCantidad())) {
                throw new StockInsuficienteException(
                        producto.getNombre(), item.getCantidad(), producto.getStock());
            }
        }

        // 2) Armar el pedido con sus líneas
        Pedido pedido = new Pedido();
        pedido.setUsuarioId(dto.getUsuarioId());

        for (ItemPedidoDTO item : dto.getItemsPedido()) {
            Producto producto = obtenerProducto(item.getProductoId());
            LineaPedido linea = new LineaPedido(producto, item.getCantidad());
            pedido.agregarLinea(linea);
        }

        // 3) Calcular total y confirmar
        pedido.calcularCostoTotal();
        pedido.setEstado(EstadoPedido.CONFIRMADO);

        // 4) Descontar stock de cada producto
        for (LineaPedido linea : pedido.getLineas()) {
            linea.getProducto().descontarStock(linea.getCantidad());
            productoRepository.save(linea.getProducto());
        }

        return pedidoRepository.save(pedido);
    }

    public Pedido actualizarEstado(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = buscarPorId(id);
        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }

    private Producto obtenerProducto(Long productoId) {
        return productoRepository.findById(productoId)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el producto con id " + productoId));
    }
}