package com.senai.infoA.segundo_projeto.repositories;

public class ContaRepository {
    private int id; 
    private String cpf; 
    private String numConta;
    private String tipoConta;
    private double saldo;
    private String nome;
    private String agencia;
    private String senha;
    
    //construtor default 
    public ContaRepository() {}

    //construtor parametrizado
    public ContaRepository(String cpf, String numConta, String tipoConta, double saldo, String nome, String agencia, String senha) {
        this.cpf = cpf;
        this.numConta = numConta;
        this.tipoConta = tipoConta;
        this.saldo = saldo;
        this.nome = nome;
        this.agencia = agencia;
        this.senha = senha;
    }


    public String getNome(){
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getcpf(){
        return cpf;
    }

    public void setcpf(String cpf) {
        this.cpf = cpf;
    }

    public String getnumConta(){
        return numConta;
    }

    public void setnumConta(String numConta) {
        this.numConta = numConta;
    }

    public String gettipoConta(){
        return tipoConta;
    }

    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void settipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public double getsaldo(){
        return saldo;
    }

    public void setsaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getagencia(){
        return agencia;
    }

    public void setagencia(String agencia) {
        this.agencia = agencia;
    }

    public String getsenha(){
        return senha;
    }

    public void setsenha(String senha) {
        this.senha = senha;
    }
}
