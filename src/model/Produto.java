package model;

public class Produto {

    private int id;
    private String nome;
    private double peso;
    private double volume;
    private boolean fragil;
    private int tempoArmazenagem;
    private double valorFinal;
    private int clienteId;

    
    public Produto(int id, String nome, double peso, double volume,
                   boolean fragil, int tempoArmazenagem,
                   double valorFinal, int clienteId) {

        this.id = id;
        this.nome = nome;
        this.peso = peso;
        this.volume = volume;
        this.fragil = fragil;
        this.tempoArmazenagem = tempoArmazenagem;
        this.valorFinal = valorFinal;
        this.clienteId = clienteId;
    }

   
    public Produto(String nome, double peso, double volume,
                   boolean fragil, int tempoArmazenagem,
                   double valorFinal, int clienteId) {

        this.nome = nome;
        this.peso = peso;
        this.volume = volume;
        this.fragil = fragil;
        this.tempoArmazenagem = tempoArmazenagem;
        this.valorFinal = valorFinal;
        this.clienteId = clienteId;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPeso() { return peso; }
    public double getVolume() { return volume; }
    public boolean isFragil() { return fragil; }
    public int getTempoArmazenagem() { return tempoArmazenagem; }
    public double getValorFinal() { return valorFinal; }
    public int getClienteId() { return clienteId; }
}
