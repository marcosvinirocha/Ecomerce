package io.github.cursodsousa.icompras.pedidos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.cursodsousa.icompras.pedidos.controller.dto.AdicaoNovoPagamentoDTO;
import io.github.cursodsousa.icompras.pedidos.controller.dto.NovoPedidoDTO;
import io.github.cursodsousa.icompras.pedidos.controller.mappers.PedidoMapper;
import io.github.cursodsousa.icompras.pedidos.model.ErroResposta;
import io.github.cursodsousa.icompras.pedidos.model.exception.ItemNaoEncontradoExcecption;
import io.github.cursodsousa.icompras.pedidos.model.exception.ValidationException;
import io.github.cursodsousa.icompras.pedidos.publisher.DetalhePedidoMapper;
import io.github.cursodsousa.icompras.pedidos.publisher.representation.DetalhePedidoRepresentation;
import io.github.cursodsousa.icompras.pedidos.service.PedidosService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidosService service;
    private final PedidoMapper mapper;
    private final DetalhePedidoMapper detalhePedidoMapper;

    @PostMapping
    public ResponseEntity<Object> criar(@RequestBody NovoPedidoDTO novoPedidoDTO) {

       try {
           var pedido = mapper.map(novoPedidoDTO);

           var novoPedido = service.criarPedido(pedido);

           return ResponseEntity.ok(novoPedido.getCodigo());
       } catch (ValidationException e) {
            var erro = new ErroResposta("Validation Error", e.getField(), e.getMessage());
            return ResponseEntity.badRequest().body(erro);
            
       }
    }

    @PostMapping("pagamentos")
    public ResponseEntity<Object> adicionarNovoPagamento(@RequestBody AdicaoNovoPagamentoDTO dto){
        try {
            service.adicionarNovoPagamento(dto.codigoPedido(), dto.dados(), dto.tipoPagamento());
            return ResponseEntity.noContent().build();
        } catch (ItemNaoEncontradoExcecption e) {
            var erro = new ErroResposta("item não encontrado", "codigoPedido", e.getMessage());
           return ResponseEntity.badRequest().body(erro);
        }
    }


    @GetMapping("{codigo}")
    public ResponseEntity<DetalhePedidoRepresentation> obterDetalhesPedido(@PathVariable("codigo") Long codigo){
        return service
        .carregarDadosCompletosPedido(codigo)
        .map(detalhePedidoMapper::map)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
    }


}
