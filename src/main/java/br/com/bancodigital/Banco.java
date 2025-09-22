package br.com.bancodigital;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void addAccount(Conta conta) {
        this.contas.add(conta);
    }

    public Stream<Conta> getAccounts() {
        return this.contas.stream();
    }

    public void exibirExtratos() {
        // Forma moderna
        this.contas.forEach(Conta::imprimirExtrato);
    }

    public Cliente getClienteById(String id) {
        UUID idParsed;
        try {
            idParsed = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            return null;
        }
        return contas.stream()
                .map(conta -> conta.getCliente())
                .filter(cliente -> cliente.getId().equals(idParsed))
                .findFirst()
                .orElse(null);
    }

    public void removeAccount(Cliente cliente) {
        // find account
        Conta conta = cliente.getAccount();
        this.contas.remove(conta);
    }

    public boolean salvarContasClientes(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, StandardCharsets.UTF_8))) {

            for (Conta conta : this.contas) {
                try {
                    writer.write(
                            conta.cliente.getNome() +
                                    "-encrypt-" +
                                    conta.getAccountType() +
                                    "-encrypt-" +
                                    conta.getAgencia() +
                                    "-encrypt-" +
                                    conta.getAccountNumber() +
                                    "-encrypt-" +
                                    String.format("%.2f", conta.getSaldo()) +
                                    "-encrypt-" +
                                    conta.getOperacoes() +
                                    "-encrypt-" +
                                    conta.cliente.getId());
                    writer.newLine();
                } catch (IOException e) {
                    System.out.println("Erro ao escrever conta: " + e.getMessage());
                }
            }
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean carregarContasClientes(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("-encrypt-");

                // Vars
                final String name = parts[0];
                final String accountType = String.valueOf(parts[1]);
                final String checkType = "CC";
                final Integer agencia = Integer.parseInt(parts[2]);
                final Integer numeroConta = Integer.parseInt(parts[3]);
                final double saldo = Double.parseDouble(parts[4].replace(",", "."));
                final List<String> operacoes = Arrays.asList(parts[5].split("-operation-"));
                final UUID clientId = UUID.fromString(parts[6]);

                Cliente cliente = new Cliente(name, clientId);
                Conta conta = checkType.equals(accountType) ? new ContaCorrente(agencia, numeroConta, cliente, saldo)
                        : new ContaPoupanca(agencia, numeroConta, cliente, saldo);
                cliente.setAccount(conta);

                conta.setOperacoes(operacoes);
                this.addAccount(conta);

            }

            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public String toString() {
        return "Bem vindo ao banco " + this.nome;
    }
}
