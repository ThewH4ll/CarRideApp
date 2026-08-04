package br.ufjf.projetopoo.modelos;
//HERDEIROS: motorista e pessoa

public class Pessoa {

    // === ATRIBUTOS ===
    private String nome;
    private String cpf;
    private Endereco endereco;
    // ==========================================

    //construtor
    public Pessoa(String nome, String cpf, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    // === GETTERS && SET ===
    public String getNome() {
        return this.nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Endereco getEndereco() {
        return this.endereco;
    }
    // ===========================================
}
