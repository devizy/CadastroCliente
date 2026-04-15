package com.ClienteCadastro.ClienteCadastro.Controller;

import com.ClienteCadastro.ClienteCadastro.Repository.Entity.ClienteEntity;
import com.ClienteCadastro.ClienteCadastro.Service.ClienteServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("cadastro")
@CrossOrigin(origins = "*")
public class ClienteController {

    private final ClienteServices clienteServices;

    public ClienteController(ClienteServices clienteServices) {
        this.clienteServices = clienteServices;
    }


    @PostMapping
    public ClienteEntity cadastrarCliente(@RequestBody ClienteEntity clienteEntity)
    {
        return clienteServices.cadastrarCliente(clienteEntity);
    }
}
