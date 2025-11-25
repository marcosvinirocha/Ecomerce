package io.github.cursodsousa.icompras.pedidos.client;

import java.util.UUID;

import org.springframework.stereotype.Component;

import io.github.cursodsousa.icompras.pedidos.model.Pedido;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j // Lombok annotation to enable logging
public class ServicoBancarioClient {

    public String solicitarPagamento(Pedido pedido) {
        // Lógica para solicitar pagamento ao serviço bancário
        log.info("Solicitando pagamento para o pedido: {}", pedido.getCodigo());
        return UUID.randomUUID().toString();
    }
}
