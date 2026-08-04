package br.ufjf.projetopoo.modelos;

import java.time.LocalDateTime; // MEXER COM TEMPO DE CARONA ETC
import java.time.Duration;

public class Carona {

    // ===ATRIBUTOS===
    private Motorista motorista;
    private Passageiro passageiro;

    private Endereco origem;
    private Endereco destino;

    private LocalDateTime inicio;
    private LocalDateTime fim;

    private int duracaoHoras;

    private String status; // "AGENDADA", "ANDAMENTO", "FINALIZADA"
    // ==========================

    // construtor
    public Carona(Passageiro passageiro, Motorista motorista, Endereco origem, Endereco destino,
                  LocalDateTime inicio,LocalDateTime fim) {
        if (origem.equals(destino)) {
            throw new IllegalArgumentException("Origem e destino nao podem ser iguais.");
        }

        this.passageiro = passageiro;
        this.motorista = motorista;
        this.origem = origem;
        this.destino = destino;

        this.inicio = inicio;
        this.fim = fim;
        this.duracaoHoras = (int)Duration.between(inicio, fim).toHours();

        this.status = "AGENDADA";
    }

    // setter so pra status & getters
    public LocalDateTime getInicioCarona() {
        return inicio;
    }

    public int getDuracaoHoras() {
        return duracaoHoras;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public Endereco getOrigem() {
        return origem;
    }

    public Endereco getDestino() {
        return destino;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
    // =====================
}
