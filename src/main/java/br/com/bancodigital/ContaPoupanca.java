package br.com.bancodigital;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
        super.accountType = "CP";
    }

    public ContaPoupanca(Cliente cliente, double saldo) {
        super(cliente, saldo);
        super.accountType = "CP";
    }

    public ContaPoupanca(int agencia, int numero, Cliente cliente) {
        super(agencia, numero, cliente);
        super.accountType = "CP";
    }

    public ContaPoupanca(int agencia, int numero, Cliente cliente, double saldo) {
        super(agencia, numero, cliente, saldo);
        super.accountType = "CP";
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {

        if (this.saldo < valor) {
            throw new SaldoInsuficienteException("Saldo insuficiente para o saque");
        }
        this.saldo -= valor;
        super.registerOperation("Saque", "-" + String.format("%.2f", valor));

    }
}
