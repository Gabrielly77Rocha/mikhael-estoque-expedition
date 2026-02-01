package dao;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {
        try {
            Connection con = Conexao.conectar();
            System.out.println("Conexão com MySQL realizada com sucesso!");
            con.close();
        } catch (Exception e) {
            System.out.println("Erro ao conectar com o banco:");
            e.printStackTrace();
        }
    }
}
