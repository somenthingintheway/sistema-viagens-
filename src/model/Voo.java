package model;

import java.time.LocalDateTime;

public class Voo {
    private Aeronave aeronave;
    private Piloto piloto;
    private String origem;
    private String destino;
    private LocalDateTime dataHora;
    private String valor;
    private String clienteNome;
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public Voo() {}

    public Voo(Aeronave aeronave, Piloto piloto, String destino, String origem, LocalDateTime dataHora, String valor, String clienteNome) {
        this.aeronave = aeronave;
        this.piloto = piloto;
        this.destino = destino;
        this.origem = origem;
        this.dataHora = dataHora;
        this.valor = valor;
        this.clienteNome = clienteNome;
    }

    // Getters
    public Aeronave getAeronave() {
        return aeronave;
    }

    public Piloto getPiloto() {
        return piloto;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getValor() {
        return valor;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    // Setters (se quiser usar também)
    public void setAeronave(Aeronave aeronave) {
        this.aeronave = aeronave;
    }

    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }
}