package com.senai.infoA.segundo_projeto.repositories;

public class CorrenteRepositories {
    private int id;  
    private String numConta;
    private String tipoConta;
    private double saldo;
    private String agencia;

     //construtor default 
     public CorrenteRepositories() {}

     //construtor parametrizado
     public CorrenteRepositories( String numConta, String tipoConta, double saldo, String agencia) {
         this.numConta = numConta;
         this.tipoConta = tipoConta;
         this.saldo = saldo;
         this.agencia = agencia;
     }

     public int getId() {
         return id;
     }

     public void setId(int id) {
         this.id = id;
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

     public double getSaldo() {
         return saldo;
     }

     public void setSaldo(double saldo) {
         this.saldo = saldo;
     }

     public String getAgencia() {
         return agencia;
     }

     public void setAgencia(String agencia) {
         this.agencia = agencia;
     }




}
