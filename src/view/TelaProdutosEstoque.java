package view;

import dao.EstoqueDAO;
import model.EstoqueResumo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TelaProdutosEstoque extends JFrame {

    public TelaProdutosEstoque() {
        setTitle("Produtos em Estoque");
        setSize(600, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Produto", "Saldo em Estoque"}, 0
        );

        JTable tabela = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabela);
        add(scroll, BorderLayout.CENTER);

        carregarDados(model);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void carregarDados(DefaultTableModel model) {
        try {
            EstoqueDAO dao = new EstoqueDAO();
            ArrayList<EstoqueResumo> lista = dao.listarEstoque();

            model.setRowCount(0); // limpa a tabela

            for (EstoqueResumo e : lista) {
                model.addRow(new Object[]{
                        e.getIdProduto(),
                        e.getNomeProduto(),
                        e.getSaldo()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar estoque:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
