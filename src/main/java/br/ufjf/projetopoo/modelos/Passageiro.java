package br.ufjf.projetopoo.modelos;

public class Passageiro extends Pessoa{
     
    private boolean taEmCarona = false;

    public Passageiro(String nome, String cpf, Endereco endereco) {
        super(nome, cpf, endereco);
    }

    public void setTaEmCarona(boolean taEmCarona) {
        this.taEmCarona = taEmCarona;
    }

    public boolean taEmCarona() {
        return taEmCarona;
    }
}
