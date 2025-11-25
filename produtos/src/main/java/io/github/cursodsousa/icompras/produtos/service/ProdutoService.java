package io.github.cursodsousa.icompras.produtos.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import io.github.cursodsousa.icompras.produtos.model.Produto;
import io.github.cursodsousa.icompras.produtos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public Produto salvar(Produto produto) {
       return produtoRepository.save(produto);
        
    }

    public Optional<Produto> obterPorCodigo(Long codigo){
        return produtoRepository.findById(codigo);
    }

    public void deletar(Produto produto) {
       
       produto.setAtivo(false);
       produtoRepository.save(produto); 
    }

}
