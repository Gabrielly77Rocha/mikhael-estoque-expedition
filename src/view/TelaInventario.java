package view;

import model.Estoque;
import model.Movimentacao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class TelaInventario extends JFrame {

    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaInventario() {

        setTitle("Inventário - Movimentações de Estoque");
        setSize(800, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel();
        modelo.addColumn("Tipo");
        modelo.addColumn("Quantidade");
        modelo.addColumn("Justificativa");
        modelo.addColumn("Observações");
        modelo.addColumn("Data/Hora");
        modelo.addColumn("Produto ID");
        modelo.addColumn("Usuário ID");
        modelo.addColumn("Localização ID");

        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);

        add(scroll, BorderLayout.CENTER);

        carregarMovimentacoes();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void carregarMovimentacoes() {

        try {
            modelo.setRowCount(0); 

            List<Movimentacao> lista = Estoque.getMovimentacoes();

            for (Movimentacao m : lista) {
                modelo.addRow(new Object[]{
                        m.getTipo(),
                        m.getQuantidade(),
                        m.getJustificativa(),
                        m.getObservacoes(),
                        m.getDataHora(),
                        m.getProdutoId(),
                        m.getUsuarioId(),
                        m.getLocalizacaoId()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar inventário:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
