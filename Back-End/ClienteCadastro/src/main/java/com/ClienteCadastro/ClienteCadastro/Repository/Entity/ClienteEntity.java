package com.ClienteCadastro.ClienteCadastro.Repository.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Table(name = "Cliente")
@Entity(name = "Cliente")
public class ClienteEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private String email;

    @Setter
     private String password;

    public void setId(Long id) {
        this.id = id;
    }

}
