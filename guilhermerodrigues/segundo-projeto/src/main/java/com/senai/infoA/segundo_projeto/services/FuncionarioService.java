package com.senai.infoA.segundo_projeto.services;

public class FuncionarioService {
    private int id; 
    private String cpf; 
    private String nome;
    private String agencia;
    private String cargo;
    
    //construtor default 
    public FuncionarioService() {}

    //construtor parametrizado
    public FuncionarioService(String cpf, String nome, String agencia, String cargo) {
        this.cpf = cpf;
        this.nome = nome;
        this.agencia = agencia;
        this.cargo = cargo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    
}
