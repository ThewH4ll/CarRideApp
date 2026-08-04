package br.ufjf.projetopoo.modelos;

public class Motorista extends Pessoa{

    private Veiculo veiculo;
    private boolean disponivel;

    //super construtor + veiculo
    public Motorista(String nome, String cpf, Endereco endereco, Veiculo veiculo) {
        super(nome, cpf, endereco);
        this.veiculo = veiculo;
        this.disponivel = true;
    }
    
    public Veiculo getVeiculo(){
        return this.veiculo;
    }
    
    public void setVeiculo(Veiculo veiculo){
        this.veiculo = veiculo;
    }
    
    public boolean taDisponivel(){
        return disponivel;
    }
    
    public void setDisponivel(boolean disponivel){ //SETAR PRA DISPONIVEL (TRUE) OU INDISPOIVEL (FALSE)
        this.disponivel = disponivel;
    }
}
