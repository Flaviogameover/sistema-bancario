package br.com.bancodigital;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
    protected String accountType;
    protected List<String> operacoes = new ArrayList<>();

    public Conta(Cliente cliente) {
        this.cliente = cliente;
        this.agencia = (int) (Math.random() * 1000);
        this.numero = (int) (Math.random() * 10000);
    }

    public Conta(Cliente cliente, double saldo) {
        this.cliente = cliente;
        this.agencia = (int) (Math.random() * 1000);
        this.numero = (int) (Math.random() * 10000);
        this.saldo = saldo;
    }

    public Conta(int agencia, int numero, Cliente cliente) {
        this.agencia = agencia;
        this.numero = numero;
        this.cliente = cliente;
    }

    public Conta(int agencia, int numero, Cliente cliente, double saldo) {
        this.agencia = agencia;
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
    }

    protected String getAccountType() {
        return this.accountType;
    }

    protected Integer getAgencia() {
        return this.agencia;
    }

    protected Integer getAccountNumber() {
        return this.numero;
    }

    protected String getOperacoes() {
        return String.join("-operation-", this.operacoes);
    }

    protected void setOperacoes(List<String> operacoes) {
        this.operacoes = operacoes;
    }

    protected void depositar(double valor) {
        this.saldo += valor;
        this.registerOperation("Depósito", "+" + String.format("%.2f", valor));
    }

    protected double getSaldo() {
        return this.saldo;
    }

    protected Cliente getCliente() {
        return this.cliente;
    }

    protected void registerOperation(String method, String amount) {
        this.operacoes.add("Registro: Operação: -" + method + "- | Valor: " + amount);
    }

    protected void imprimirExtrato() {
        System.out.println("\n--- Extrato Conta ---");
        System.out.println(String.format("ID do cliente: %s", this.cliente.getId()));
        System.out.println(String.format("Cliente: %s", this.cliente.getNome()));
        System.out.println(String.format("Agencia: %d", this.agencia));
        System.out.println(String.format("Numero: %d", this.numero));
        if (operacoes.size() < 1) {
            System.out.println("Sem registro de operações");
        } else {
            operacoes.forEach(line -> {
                System.out.println(line);
            });
        }
        System.out.println(String.format("Saldo: %.2f", this.saldo));
    }

    protected abstract void sacar(double valor) throws SaldoInsuficienteException;
}
