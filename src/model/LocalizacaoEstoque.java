package model;

public class LocalizacaoEstoque {

    private int idLocalizacao;
    private String corredor;
    private String prateleira;
    private String apartamento;

    public LocalizacaoEstoque(String corredor, String prateleira, String apartamento) {
        this.corredor = corredor;
        this.prateleira = prateleira;
        this.apartamento = apartamento;
    }

    public int getIdLocalizacao() {
        return idLocalizacao;
    }

    public void setIdLocalizacao(int idLocalizacao) {
        this.idLocalizacao = idLocalizacao;
    }

    public String getCorredor() {
        return corredor;
    }

    public void setCorredor(String corredor) {
        this.corredor = corredor;
    }

    public String getPrateleira() {
        return prateleira;
    }

    public void setPrateleira(String prateleira) {
        this.prateleira = prateleira;
    }

    public String getApartamento() {
        return apartamento;
    }

    public void setApartamento(String apartamento) {
        this.apartamento = apartamento;
    }
}
