package Banco;

import java.util.Scanner;

abstract class Conta {

    Scanner sc = new Scanner(System.in);

    private int numero;
    private int agencia;
    private String titular;
    protected double saldo = 10;

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Conta(double saldo, String titular, int agencia, int numero) {
        this.saldo = saldo;
        this.titular = titular;
        this.agencia = agencia;
        this.numero = numero;
    }

    public void depositar(double valor){
        System.out.println("Qual o valor deseja depositar ");
        valor = sc.nextDouble();

        saldo = (saldo + valor);

    }

    public void sacar(double valor){
        System.out.println("Qual o valor deseja sacar ");
        valor = sc.nextDouble();

        saldo = (saldo - valor);

    }


    public void exibirsaldo(){
        System.out.print("Senhor(a)" + titular + " O seu saldo é de R$" + saldo);
    }

    abstract void calculartarifamensal();
}
