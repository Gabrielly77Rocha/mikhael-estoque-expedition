package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPosicaoEstoque extends JFrame {

    public TelaPosicaoEstoque() {

        setTitle("Posição de Estoque");
        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel titulo = new JLabel("Posição de Estoque", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Apartamento", "Corredor", "Prateleira", "Produto", "Cliente"}, 0
        );

        model.addRow(new Object[]{"101", "A", "01", "Notebook", "Empresa Alpha"});
        model.addRow(new Object[]{"202", "B", "02", "Monitor", "Empresa Beta"});

        JTable tabela = new JTable(model);

        JButton btnVoltar = new JButton("Voltar ao Menu");
        btnVoltar.addActionListener(e -> {
            new TelaMenu();
            dispose();
        });

        add(titulo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnVoltar, BorderLayout.SOUTH);

        setVisible(true);
    }
}
