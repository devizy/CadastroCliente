package com.ClienteCadastro.ClienteCadastro.Service;

import com.ClienteCadastro.ClienteCadastro.Repository.ClienteRepository;
import com.ClienteCadastro.ClienteCadastro.Repository.Entity.ClienteEntity;
import org.springframework.stereotype.Service;

@Service
public class ClienteServices {

    private final ClienteRepository clienteRepository;


    public ClienteServices(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;

    }

    public ClienteEntity cadastrarCliente(ClienteEntity clienteEntity){

        return clienteRepository.save(clienteEntity);

    }

}
