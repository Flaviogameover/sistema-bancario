package br.com.bancodigital;

import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        final String filename ="./src/main/java/br/com/bancodigital/Banco.csv";
        final Banco banco = new Banco("Limite do Infinito");
        final Scanner scanner = new Scanner(System.in);
        engine(filename, scanner, banco);
    }

    public static void engine(String filename, Scanner scanner, Banco banco) {
        // Dados
        banco.carregarContasClientes(filename);

        // Variaveis de controle

        Integer option = -1;
        Integer secondaryOption = -1;
        Integer confirmation = -1;
        boolean start = true;
        boolean startOption = false;
        while (start) {
            System.out.println("\n" + banco.toString());

            System.out.println("\nOpções disponíveis:\n");
            System.out.println("1 - Adicionar nova conta");
            System.out.println("2 - Exibir extrato das contas");
            System.out.println("3 - Buscar cliente");
            System.out.println("4 - Editar conta");
            System.out.println("5 - Salvar dados");
            System.out.println("6 - Carregar dados");
            System.out.println("7 - Gerar ids");
            System.out.println("8 - Contas cadastradas");

            System.out.println("0 - Salvar e Sair");

            System.out.print("\nEscolha uma opção: ");
            try {
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                option = -1;
            }

            scanner.nextLine(); // Consumes \n
            switch (option) {
                case 1:
                    String nome;
                    Conta newConta;
                    String accountType;

                    customMessage("Novo cliente", "INFO");

                    System.out.print("\nDigite o nome do cliente: ");
                    nome = scanner.nextLine();
                    System.out.print("\nDigite o tipo de conta: 'CC'=Conta Corrente | 'CP'=Conta Poupança: ");
                    accountType = scanner.nextLine();

                    Cliente newCliente = new Cliente(nome);
                    if (accountType.equals("CC")) {
                        newConta = new ContaCorrente(newCliente);
                    } else if (accountType.equals("CP")) {
                        newConta = new ContaPoupanca(newCliente);
                    } else {
                        customMessage("Dados inválidos", "INFO");
                        continue;
                    }
                    customMessage("Cliente cadastrado!", "INFO");
                    newCliente.setAccount(newConta);
                    banco.addAccount(newConta);
                    newCliente.getAccount().imprimirExtrato();
                    break;
                case 2:
                    if (banco.getAccounts().count() < 1) {
                        customMessage("Sem dados para buscar clientes", "INFO");
                        break;
                    }

                    banco.exibirExtratos();

                    break;
                case 3:
                    if (banco.getAccounts().count() < 1) {
                        customMessage("Sem dados para buscar clientes", "INFO");
                        break;
                    }

                    String id;
                    System.out.print("\nDigite o ID do cliente: ");
                    id = scanner.nextLine();

                    // id test 284cd164-de92-4c9f-bbf6-5ef543323183
                    Cliente cliente = banco.getClienteById(id);
                    if (cliente != null) {
                        startOption = true;
                        while (startOption) {
                            customMessage("Cliente " + cliente.getNome() + " encontrado", "INFO");
                            System.out.println("\nOpções disponíveis:\n");
                            System.out.println("1 - Ver informações da conta");
                            System.out.println("2 - Excluir conta");
                            System.out.println("0 - Voltar para o menu");

                            System.out.print("\nEscolha uma opção: ");
                            try {
                                secondaryOption = scanner.nextInt();
                            } catch (InputMismatchException e) {
                                secondaryOption = -1;
                            }
                            scanner.nextLine(); // Consumes \n

                            switch (secondaryOption) {
                                case 1:
                                    // printar informacoes
                                    cliente.getAccount().imprimirExtrato();
                                    break;
                                case 2:
                                    // excluir
                                    System.out.println("\nOpções disponíveis:\n");
                                    System.out.println("1 - Confirmar");
                                    System.out.println("2 - Voltar");
                                    System.out.println("0 - Voltar para o menu");

                                    System.out.print("\nEscolha uma opção: ");
                                    confirmation = scanner.nextInt();
                                    if (confirmation.equals(1)) {
                                        banco.removeAccount(cliente);
                                        customMessage("Conta excluída", "INFO");
                                        customMessage("Retornando ao menu...", "INFO");
                                        startOption = false;
                                        secondaryOption = -1;
                                        confirmation = -1;
                                    } else if (confirmation.equals(0)) {
                                        customMessage("Retornando ao menu...", "INFO");
                                        startOption = false;
                                        secondaryOption = -1;
                                        confirmation = -1;
                                    } else {
                                        continue;
                                    }
                                    scanner.nextLine(); // Consumes \n
                                    break;
                                case 0:
                                    customMessage("Voltando para o menu...", "INFO");
                                    startOption = false;
                                    secondaryOption = -1;
                                    break;
                                default:
                                    break;
                            }
                        }

                    } else {
                        customMessage("Cliente não encontrado", "INFO");
                    }
                    break;
                case 5:
                    customMessage("Salvando dados...", "INFO");
                    if (banco.salvarContasClientes(filename)) {
                        customMessage("Dados salvos", "INFO");
                        System.out.println();
                    } else {
                        customMessage("Dados corrompidos", "ERROR");
                    }
                    break;
                case 6:
                    customMessage("Carregando dados...", "INFO");
                    if (banco.carregarContasClientes(filename)) {
                        customMessage(banco.getAccounts().count() + " dados(s) carregado(s)!", "INFO");
                        System.out.println();
                    } else {
                        customMessage("Dados corrompidos", "ERROR");
                    }
                    break;
                case 7:
                    if (banco.getAccounts().count() < 1) {
                        customMessage("Sem dados para gerar ids.", "INFO");
                        break;
                    }
                    banco.getAccounts().map(conta -> conta.getCliente()).map(item -> {
                        item.generateId();
                        return item;
                    });
                    break;
                case 8:
                    System.out.println(banco.getAccounts().count());
                    break;
                case 0:
                    banco.salvarContasClientes(filename);
                    start = false;
                    customMessage("Saindo...", "INFO");
                    break;
                default:
                    customMessage("Opção inválida", "ERROR");
                    break;
            }
        }
    }

    public static void customMessage(String message, String messageType) {
        System.out.println("\n" + messageType + ": --- " + message + " ---");
    }

}
