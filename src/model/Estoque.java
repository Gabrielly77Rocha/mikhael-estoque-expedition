package model;

import dao.EstoqueDAO;
import dao.ProdutoDAO;
import dao.MovimentacaoDAO;
import java.util.List;


public class Estoque {

    private static EstoqueDAO estoqueDAO = new EstoqueDAO();
    private static ProdutoDAO produtoDAO = new ProdutoDAO();
    private static MovimentacaoDAO movimentacaoDAO = new MovimentacaoDAO();

   
    public static List<EstoqueResumo> obterEstoqueAtual() throws Exception {
        return estoqueDAO.listarEstoque();
    }


    public static List<Movimentacao> getMovimentacoes() throws Exception {
        return movimentacaoDAO.listar();
    }


    public static Produto buscarProdutoPorNome(String nome) throws Exception {
        return produtoDAO.buscarPorNome(nome);
    }


    public static void registrarMovimentacao(Movimentacao m) throws Exception {
        movimentacaoDAO.inserir(m);
    }
}
