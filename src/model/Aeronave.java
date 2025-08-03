package model;

public class Aeronave {
    private int id;
    private String modelo;
    private String identificacao;
    private int capacidade;

    public Aeronave(int id, String modelo, String identificacao, int capacidade) {
        this.id = id;
        this.modelo = modelo;
        this.identificacao = identificacao;
        this.capacidade = capacidade;
    }

    public Aeronave(String modelo, String identificacao, int capacidade) {
        this.modelo = modelo;
        this.identificacao = identificacao;
        this.capacidade = capacidade;
    }

    public Aeronave() {}

    public int getId() {
        return id;
    }

    public String getModelo() {
        return modelo;
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public int getCapacidade() {
        return capacidade;
    }

 @Override
public String toString() {
    return this.getModelo();
}
}