package com.senai.infoA.segundo_projeto.repositories;

public class PessoaRepository {
    private int id; 
    private String cpf; 
    private String numConta;
    private String tipoConta;
    private String senha;
    
    //construtor default 
    public PessoaRepository() {}

    //construtor parametrizado
    public PessoaRepository(String cpf, String numConta, String tipoConta,String senha) {
        this.cpf = cpf;
        this.numConta = numConta;
        this.tipoConta = tipoConta;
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

    public String getNumConta() {
        return numConta;
    }

    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    

}
