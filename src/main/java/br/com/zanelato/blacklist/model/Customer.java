package br.com.zanelato.blacklist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Customer {

    @Id
    private String cpf;
    private String name;

    public Customer() {
    }

    public Customer(final String cpf, final String name) {
        this.cpf = cpf;
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public Customer setCpf(String cpf) {
        this.cpf = cpf;
        return this;
    }

    public String getName() {
        return name;
    }

    public Customer setName(String name) {
        this.name = name;
        return this;
    }

}