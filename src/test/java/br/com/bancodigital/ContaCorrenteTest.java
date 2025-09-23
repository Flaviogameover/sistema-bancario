package br.com.bancodigital;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContaCorrenteTest {

    @Test
    public void testDepositarValorPositivo() {
        Cliente cliente = new Cliente("Flávio");
        ContaCorrente conta = new ContaCorrente(cliente);

        conta.depositar(75);

        assertEquals(75, conta.getSaldo());
    }

    @Test
    public void testSacarComSucesso() {
        // Arrange
        Cliente cliente = new Cliente("Jorge");
        double saldo = 100f;
        Conta conta = new ContaCorrente(cliente, saldo);
        double valor = 75f;
        double valorTaxa = ((valor) + (valor * 0.02f));


        // Act
        assertDoesNotThrow(()->{
            conta.sacar(75);
        });

        // Assert
        assertEquals(saldo-valorTaxa, conta.getSaldo());
    }

    @Test
    public void testSacarContaCorrenteSaldoInsuficiente() {
        Cliente cliente = new Cliente("Jorge");
        Conta conta = new ContaCorrente(cliente, 175);

        assertThrows(SaldoInsuficienteException.class, () -> {
            conta.sacar(200.0); // Esta ação deve falhar
        });

    }
}