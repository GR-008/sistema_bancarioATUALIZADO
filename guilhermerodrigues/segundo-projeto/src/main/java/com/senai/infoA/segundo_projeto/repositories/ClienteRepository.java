package com.senai.infoA.segundo_projeto.repositories;

public class ClienteRepository {
    private int id;
    private String tipoConta;
    private double saldo;
    private String nome;
    private String senha;

    public ClienteRepository() {}

    //construtor parametrizado
    public ClienteRepository(String tipoConta, double saldo, String nome, String agencia, String senha) {
        this.tipoConta = tipoConta;
        this.saldo = saldo;
        this.nome = nome;
        this.senha = senha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }



    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    



    
}
