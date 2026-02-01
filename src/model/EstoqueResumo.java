package model;

public class EstoqueResumo {

    private int idProduto;
    private String nomeProduto;
    private int saldo;

    public EstoqueResumo(int idProduto, String nomeProduto, int saldo) {
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.saldo = saldo;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public int getSaldo() {
        return saldo;
    }
}
