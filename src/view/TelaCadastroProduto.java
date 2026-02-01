package view;

import dao.ProdutoDAO;
import model.Produto;

import javax.swing.*;
import java.awt.*;

public class TelaCadastroProduto extends JFrame {

    public TelaCadastroProduto() {
        setTitle("Cadastro de Produto");
        setSize(400, 400);
        setLayout(new GridLayout(8, 2));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTextField txtNome = new JTextField();
        JTextField txtPeso = new JTextField();
        JTextField txtVolume = new JTextField();
        JCheckBox chkFragil = new JCheckBox("Frágil");
        JTextField txtTempo = new JTextField();
        JTextField txtValor = new JTextField();
        JTextField txtClienteId = new JTextField();

        JButton btnSalvar = new JButton("Salvar");

        btnSalvar.addActionListener(e -> {
            try {
                Produto p = new Produto(
                        txtNome.getText(),
                        Double.parseDouble(txtPeso.getText()),
                        Double.parseDouble(txtVolume.getText()),
                        chkFragil.isSelected(),
                        Integer.parseInt(txtTempo.getText()),
                        Double.parseDouble(txtValor.getText()),
                        Integer.parseInt(txtClienteId.getText())
                );

                ProdutoDAO dao = new ProdutoDAO();
                dao.inserir(p);

                JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Erro ao cadastrar produto:\n" + ex.getMessage(),
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        add(new JLabel("Nome:"));
        add(txtNome);
        add(new JLabel("Peso:"));
        add(txtPeso);
        add(new JLabel("Volume:"));
        add(txtVolume);
        add(new JLabel(""));
        add(chkFragil);
        add(new JLabel("Tempo armazenagem:"));
        add(txtTempo);
        add(new JLabel("Valor final:"));
        add(txtValor);
        add(new JLabel("ID do Cliente:"));
        add(txtClienteId);
        add(new JLabel());
        add(btnSalvar);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
