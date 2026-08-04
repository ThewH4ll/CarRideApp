package br.ufjf.projetopoo.modelos;
// MOTORISTA TEM VEICULO
// CUIDADO COM: anoFabricaco, só >= 2016.

public class Veiculo {

    // === ATRIBUTOS ===
    private String nomeVeiculo;
    private String modeloVeiculo;
    private String placaVeiculo;
    private String chassiVeiculo;
    private int anoFabricacao = 0;
    private String corVeiculo;
    // =============================

    //construtor
    public Veiculo(String nomeVeiculo, String modeloVeiculo, String placaVeiculo,
            String chassiVeiculo, int anoFabricacao, String corVeiculo) {

        this.nomeVeiculo = nomeVeiculo;
        this.modeloVeiculo = modeloVeiculo;
        this.placaVeiculo = placaVeiculo;
        this.chassiVeiculo = chassiVeiculo;

        if (anoFabricacao < 2016) {
            this.anoFabricacao = 0;
        } else {
            this.anoFabricacao = anoFabricacao;
        }

        this.corVeiculo = corVeiculo;
    }

    //        ====== GETTERS && SETTERS  =====
    public void setNomeVeiculo(String nomeVeiculo) {
        this.nomeVeiculo = nomeVeiculo;
    }

    public String getNomeVeiculo() {
        return this.nomeVeiculo;
    }

    public void setModeloVeiculo(String modeloVeiculo) {
        this.modeloVeiculo = modeloVeiculo;
    }

    public String getModeloVeiculo() {
        return this.modeloVeiculo;
    }

    public String getPlacaVeiculo() {
        return this.placaVeiculo;
    }

    public String getChassiVeiculo() {
        return this.chassiVeiculo;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        if (anoFabricacao < 2016) {
            System.out.println("Ano inválido.");
            return;
        }
        this.anoFabricacao = anoFabricacao;
    }

    public int getAnoFabricacao() {
        return this.anoFabricacao;
    }

    public void setCorVeiculo(String corVeiculo) {
        this.corVeiculo = corVeiculo;
    }

    public String getCorVeiculo() {
        return this.corVeiculo;
    }
    // ==========================================================
}
