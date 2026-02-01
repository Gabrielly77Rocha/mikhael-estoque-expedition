package dao;

import model.Movimentacao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoDAO {

    public List<Movimentacao> listar() throws Exception {

        List<Movimentacao> lista = new ArrayList<>();

        String sql = "SELECT * FROM movimentacao ORDER BY data_hora DESC";
        Connection con = Conexao.conectar();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Movimentacao m = new Movimentacao(
                    rs.getInt("id_movimentacao"),
                    rs.getString("tipo"),
                    rs.getInt("quantidade"),
                    rs.getString("justificativa"),
                    rs.getString("observacoes"),
                    rs.getTimestamp("data_hora"),
                    rs.getInt("produto_id"),
                    rs.getInt("usuario_id"),
                    rs.getInt("localizacao_id")
            );
            lista.add(m);
        }

        con.close();
        return lista;
    }

    public void inserir(Movimentacao m) throws Exception {

        String sql =
            "INSERT INTO movimentacao " +
            "(tipo, quantidade, justificativa, observacoes, data_hora, produto_id, usuario_id, localizacao_id) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Connection con = Conexao.conectar();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, m.getTipo());
        ps.setInt(2, m.getQuantidade());
        ps.setString(3, m.getJustificativa());
        ps.setString(4, m.getObservacoes());
        ps.setTimestamp(5, m.getDataHora());
        ps.setInt(6, m.getProdutoId());
        ps.setInt(7, m.getUsuarioId());
        ps.setInt(8, m.getLocalizacaoId());

        ps.executeUpdate();
        con.close();
    }
}
