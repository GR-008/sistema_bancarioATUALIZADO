package com.senai.infoA.segundo_projeto.repositories;

public class DiretorRepository {
    private int id; 
    private String cpf; 
    private String nome;
    private String agencia;
    private String senha;
    
    //construtor default 
    public DiretorRepository() {}

    //construtor parametrizado
    public DiretorRepository(String cpf, String numConta, String tipoConta, double saldo, String nome, String agencia, String senha) {
        this.cpf = cpf;
        this.nome = nome;
        this.agencia = agencia;
        this.senha = senha;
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }


    
}
