package view;

import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    public TelaLogin() {

        setTitle("Projeto Expedição - Login");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(3, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtUser = new JTextField();
        JPasswordField txtSenha = new JPasswordField();

        JButton btnEntrar = new JButton("Entrar");

        btnEntrar.addActionListener(e -> {
            if (!txtUser.getText().isEmpty()) {
                new TelaMenu();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Preencha os dados!");
            }
        });

        painel.add(new JLabel("Usuário:"));
        painel.add(txtUser);
        painel.add(new JLabel("Senha:"));
        painel.add(txtSenha);
        painel.add(new JLabel());
        painel.add(btnEntrar);

        add(painel);
        setVisible(true);
    }
}
