package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import model.Cliente;

public class TelaClientes extends JFrame {

    public static ArrayList<Cliente> clientes = new ArrayList<>();

    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaClientes() {

        setTitle("Clientes");
        setSize(650, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel(
                new String[]{"Empresa", "Email", "Telefone"}, 0
        );

        tabela = new JTable(modelo);
        carregarClientes();

        JButton btnNovo = new JButton("Novo Cliente");
        btnNovo.addActionListener(e -> new TelaCadastroCliente());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnNovo, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void carregarClientes() {
        modelo.setRowCount(0);
        for (Cliente c : clientes) {
            modelo.addRow(new Object[]{
                c.getNome(),
                c.getEmail(),
                c.getTelefone()
            });
        }
    }
}
