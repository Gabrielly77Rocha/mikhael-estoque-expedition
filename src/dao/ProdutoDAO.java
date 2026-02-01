package dao;

import model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProdutoDAO {


    public void inserir(Produto p) throws Exception {

        String sql =
            "INSERT INTO produto " +
            "(nome_item, peso, volume, fragil, tempo_armazenagem, valor_final, cliente_id) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection con = Conexao.conectar();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getNome());
        ps.setDouble(2, p.getPeso());
        ps.setDouble(3, p.getVolume());
        ps.setBoolean(4, p.isFragil());
        ps.setInt(5, p.getTempoArmazenagem());
        ps.setDouble(6, p.getValorFinal());
        ps.setInt(7, p.getClienteId());

        ps.executeUpdate();
        con.close();
    }

    
    public Produto buscarPorNome(String nome) throws Exception {

        String sql = "SELECT * FROM produto WHERE nome_item = ?";
        Connection con = Conexao.conectar();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, nome);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Produto p = new Produto(
                    rs.getInt("id_produto"),
                    rs.getString("nome_item"),
                    rs.getDouble("peso"),
                    rs.getDouble("volume"),
                    rs.getBoolean("fragil"),
                    rs.getInt("tempo_armazenagem"),
                    rs.getDouble("valor_final"),
                    rs.getInt("cliente_id")
            );
            con.close();
            return p;
        }

        con.close();
        return null;
    }
}
