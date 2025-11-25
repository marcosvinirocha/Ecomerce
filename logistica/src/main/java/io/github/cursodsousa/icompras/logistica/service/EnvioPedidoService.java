package io.github.cursodsousa.icompras.logistica.service;

import java.util.Random;

import org.springframework.stereotype.Service;

import io.github.cursodsousa.icompras.logistica.model.AtualizacaoEnvioPedido;
import io.github.cursodsousa.icompras.logistica.model.StatusPedido;
import io.github.cursodsousa.icompras.logistica.publisher.EnvioPedidoPublisher;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnvioPedidoService {

    private final EnvioPedidoPublisher publisher;

    public void enviar(Long codigoPedido, String urlNotaPedido) {
        var codigoRastreio = gerarCodigoRastreio();
        var atualizacaoRepresentation = new AtualizacaoEnvioPedido(codigoPedido, StatusPedido.ENVIADO, codigoRastreio);
        publisher.enviar(atualizacaoRepresentation);
    };

    private String gerarCodigoRastreio() {
        var random = new Random();
        char letra1 = (char) ('A' + random.nextInt(26));
        char letra2 = (char) ('B' + random.nextInt(26));

        int numeros = 100000000 + random.nextInt(900000000);

        return ""+ letra1 + letra2 + numeros + "BR";
    }

}
