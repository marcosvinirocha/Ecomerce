package io.github.cursodsousa.icompras.pedidos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.cursodsousa.icompras.pedidos.model.ItemPedido;
import io.github.cursodsousa.icompras.pedidos.model.Pedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    List<ItemPedido> findByPedido(Pedido pedido);

}
