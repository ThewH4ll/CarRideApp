package br.ufjf.projetopoo.modelos;
//PESSOA TEM ENDERECO
//FALTA FAZER TIPO LOGRADOUR AINDA.
//CUIDADO COM: tipoLogradouro, usar enum(?)

public class Endereco {

    //          === ATRIBUTOS ===
    private String tipoLogradouro;
    private String nomeLogradouro;
    private int numeroMoradia;
    private String bairro;
    private String cidade;
    private String estado;
    private String pais;
    private String cep;
    // ====================================

    //construtor
    public Endereco(String tipoLogradouro, String nomeLogradouro, int numeroMoradia,
                String bairro, String cidade, String estado, String pais, String cep) {
    this.tipoLogradouro = tipoLogradouro;
    this.nomeLogradouro = nomeLogradouro;
    this.numeroMoradia = numeroMoradia;
    this.bairro = bairro;
    this.cidade = cidade;
    this.estado = estado;
    this.pais = pais;
    this.cep = cep;
}
    
    
    //        ====== GETTERS & SETTERS =====
    public void setTipoLogradouro(String tipoLogradouro) {
        this.tipoLogradouro = tipoLogradouro;
    }
    
    public String getTipoLogradouro(){
        return this.tipoLogradouro;
    }

    public void setNomeLogradouro(String nomeLogradouro) {
        this.nomeLogradouro = nomeLogradouro;
    }

    public String getNomeLogradouro() {
        return this.nomeLogradouro;
    }

    public void setNumeroMoradia(int numeroMoradia) {
        this.numeroMoradia = numeroMoradia;
    }

    public int getNumeroMoradia() {
        return this.numeroMoradia;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getBairro() {
        return this.bairro;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCidade() {
        return this.cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getPais() {
        return this.pais;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCep() {
        return this.cep;
    }
    // =====================================
}
