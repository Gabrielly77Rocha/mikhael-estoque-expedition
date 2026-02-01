package model;

import java.sql.Timestamp;

public class Movimentacao {

    private int id;
    private String tipo;
    private int quantidade;
    private String justificativa;
    private String observacoes;
    private Timestamp dataHora;
    private int produtoId;
    private int usuarioId;
    private int localizacaoId;

    public Movimentacao(int id, String tipo, int quantidade,
                        String justificativa, String observacoes,
                        Timestamp dataHora,
                        int produtoId, int usuarioId, int localizacaoId) {

        this.id = id;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.justificativa = justificativa;
        this.observacoes = observacoes;
        this.dataHora = dataHora;
        this.produtoId = produtoId;
        this.usuarioId = usuarioId;
        this.localizacaoId = localizacaoId;
    }

    public Movimentacao(String tipo, int quantidade,
                        String justificativa, String observacoes,
                        Timestamp dataHora,
                        int produtoId, int usuarioId, int localizacaoId) {

        this.tipo = tipo;
        this.quantidade = quantidade;
        this.justificativa = justificativa;
        this.observacoes = observacoes;
        this.dataHora = dataHora;
        this.produtoId = produtoId;
        this.usuarioId = usuarioId;
        this.localizacaoId = localizacaoId;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public int getQuantidade() { return quantidade; }
    public String getJustificativa() { return justificativa; }
    public String getObservacoes() { return observacoes; }
    public Timestamp getDataHora() { return dataHora; }
    public int getProdutoId() { return produtoId; }
    public int getUsuarioId() { return usuarioId; }
    public int getLocalizacaoId() { return localizacaoId; }
}
