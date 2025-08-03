package model;

public class Piloto {
    private int id;
    private String nome;
    private String cpf;
    private String licenca;

    // Construtor com ID
    public Piloto(int id, String nome, String cpf, String licenca) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.licenca = licenca;
    }

    // Construtor sem ID
    public Piloto(String nome, String cpf, String licenca) {
        this.nome = nome;
        this.cpf = cpf;
        this.licenca = licenca;
    }

    // Construtor vazio
    public Piloto() {}

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getLicenca() { return licenca; }
    public void setLicenca(String licenca) { this.licenca = licenca; }

    @Override
    public String toString() {
        return nome;
    }
}
