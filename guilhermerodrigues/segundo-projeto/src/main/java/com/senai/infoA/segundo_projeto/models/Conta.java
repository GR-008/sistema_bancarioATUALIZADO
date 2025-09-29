package com.senai.infoA.segundo_projeto.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "conta")

public class Conta {
    
    //lista de atributos
    @Id //gera um campo: primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    private int id;

    @Column(name = "cpf")
    private String cpf;

    @Column(name = "num_conta")
    private String numConta;

    @Column(name = "tipo_conta")
    private String tipoConta;

    @Column(name = "nome")
    private String nome;

    @Column(name = "agencia")
    private String agencia;

    @Column(name = "senha")
    private String senha;

    
    //construtor default 
    public Conta() {}

    //construtor parametrizado
    public Conta(String cpf, String numConta, String tipoConta, String nome, String agencia, String senha) {
        this.cpf = cpf;
        this.numConta = numConta;
        this.tipoConta = tipoConta;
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

