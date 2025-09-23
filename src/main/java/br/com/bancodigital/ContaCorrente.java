package br.com.bancodigital;

public class ContaCorrente extends Conta {
    private double taxa = 0.02f;

    public ContaCorrente(Cliente cliente) {
        super(cliente);
        super.accountType = "CC";
    }

    public ContaCorrente(Cliente cliente, double saldo) {
        super(cliente, saldo);
        super.accountType = "CC";
    }

    public ContaCorrente(int agencia, int numero, Cliente cliente) {
        super(agencia, numero, cliente);
        super.accountType = "CC";
    }

    public ContaCorrente(int agencia, int numero, Cliente cliente, double saldo) {
        super(agencia, numero, cliente, saldo);
        super.accountType = "CC";
    }

    @Override
    public void sacar(double valor) throws SaldoInsuficienteException {
        double valorTaxa = ((valor) + (valor * this.taxa));
        if (this.saldo < valorTaxa) {
            throw new SaldoInsuficienteException("Saldo insuficiente para o saque");
        }
        this.saldo -= valorTaxa;
        super.registerOperation("Saque", "-" + String.format("%.2f", valorTaxa));
    }

}
