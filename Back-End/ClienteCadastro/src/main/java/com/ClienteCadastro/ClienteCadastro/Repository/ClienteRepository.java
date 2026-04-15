package com.ClienteCadastro.ClienteCadastro.Repository;


import com.ClienteCadastro.ClienteCadastro.Repository.Entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteEntity,Long> {
}
