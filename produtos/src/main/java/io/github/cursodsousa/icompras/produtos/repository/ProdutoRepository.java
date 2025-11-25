package io.github.cursodsousa.icompras.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.cursodsousa.icompras.produtos.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
