package view;

import dao.ClienteDAO;
import model.Cliente;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroCliente extends JFrame {

    public TelaCadastroCliente() {
        setTitle("Cadastro de Cliente");
        setSize(400, 250);
        setLayout(new GridLayout(4, 2));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextField txtNome = new JTextField();
        JTextField txtEmail = new JTextField();
        JTextField txtTelefone = new JTextField();

        JButton btnSalvar = new JButton("Salvar");

        btnSalvar.addActionListener(e -> {
            try {
                Cliente c = new Cliente(
                        txtNome.getText(),
                        txtEmail.getText(),
                        txtTelefone.getText()
                );

                ClienteDAO dao = new ClienteDAO();
                dao.inserir(c);

                JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao cadastrar cliente:\n" + ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        add(new JLabel("Nome:"));
        add(txtNome);
        add(new JLabel("Email:"));
        add(txtEmail);
        add(new JLabel("Telefone:"));
        add(txtTelefone);
        add(new JLabel());
        add(btnSalvar);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
