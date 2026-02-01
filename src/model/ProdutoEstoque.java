package model;

public class ProdutoEstoque {

    private Produto produto;
    private int quantidade;
    private LocalizacaoEstoque localizacao;

    public ProdutoEstoque(Produto produto, int quantidade, LocalizacaoEstoque localizacao) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.localizacao = localizacao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public LocalizacaoEstoque getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(LocalizacaoEstoque localizacao) {
        this.localizacao = localizacao;
    }
}
