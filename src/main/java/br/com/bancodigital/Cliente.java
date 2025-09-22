package br.com.bancodigital;
import java.util.UUID;

public class Cliente {
    private String nome;
    private UUID uuid;
    private Conta conta;

    public Cliente(String nome) {
        this.nome = nome;
        this.uuid = UUID.randomUUID();
    }

    public Cliente(String nome, UUID uuid) {
        this.nome = nome;
        this.uuid = uuid;
    }

    public Conta getAccount() {
        return this.conta;
    }

    public void setAccount(Conta conta) {
        this.conta = conta;
    }

    public String getNome() {
        return this.nome;
    }

    public UUID getId() {
        return this.uuid;
    }

    public void generateId() {
        this.uuid = UUID.randomUUID();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
}
