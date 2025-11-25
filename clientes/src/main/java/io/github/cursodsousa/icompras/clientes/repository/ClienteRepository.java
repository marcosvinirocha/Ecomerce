package io.github.cursodsousa.icompras.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.cursodsousa.icompras.clientes.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
