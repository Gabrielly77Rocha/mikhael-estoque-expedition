package dao;

import model.EstoqueResumo;
import java.sql.*;
import java.util.ArrayList;

public class EstoqueDAO {

    public ArrayList<EstoqueResumo> listarEstoque() throws Exception {

        ArrayList<EstoqueResumo> lista = new ArrayList<>();

        String sql =
            "SELECT p.id_produto, p.nome_item, " +
            "SUM(CASE " +
            "WHEN m.tipo = 'entrada' THEN m.quantidade " +
            "ELSE -m.quantidade END) AS saldo_estoque " +
            "FROM produto p " +
            "LEFT JOIN movimentacao m ON p.id_produto = m.produto_id " +
            "GROUP BY p.id_produto, p.nome_item";

        Connection con = Conexao.conectar();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            EstoqueResumo er = new EstoqueResumo(
                rs.getInt("id_produto"),
                rs.getString("nome_item"),
                rs.getInt("saldo_estoque")
            );
            lista.add(er);
        }

        con.close();
        return lista;
    }
}
