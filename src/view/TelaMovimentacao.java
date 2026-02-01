package view;

import model.Movimentacao;
import model.Produto;
import model.Estoque;

import javax.swing.*;
import java.awt.*;
import java.sql.Timestamp;

public class TelaMovimentacao extends JFrame {

    private JTextField txtProduto;
    private JTextField txtQuantidade;
    private JTextField txtJustificativa;
    private JTextField txtObservacoes;
    private JComboBox<String> cbTipo;

    public TelaMovimentacao() {

        setTitle("Movimentação de Estoque");
        setSize(400, 350);
        setLayout(new GridLayout(6, 2));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        cbTipo = new JComboBox<>(new String[]{"entrada", "saida"});
        txtProduto = new JTextField();
        txtQuantidade = new JTextField();
        txtJustificativa = new JTextField();
        txtObservacoes = new JTextField();

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.addActionListener(e -> registrarMovimentacao());

        add(new JLabel("Tipo:"));
        add(cbTipo);
        add(new JLabel("Nome do Produto:"));
        add(txtProduto);
        add(new JLabel("Quantidade:"));
        add(txtQuantidade);
        add(new JLabel("Justificativa:"));
        add(txtJustificativa);
        add(new JLabel("Observações:"));
        add(txtObservacoes);
        add(new JLabel());
        add(btnRegistrar);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void registrarMovimentacao() {
        try {
            Produto produto = Estoque.buscarProdutoPorNome(txtProduto.getText());

            if (produto == null) {
                JOptionPane.showMessageDialog(this, "Produto não encontrado!");
                return;
            }

            Movimentacao m = new Movimentacao(
                    cbTipo.getSelectedItem().toString(),
                    Integer.parseInt(txtQuantidade.getText()),
                    txtJustificativa.getText(),
                    txtObservacoes.getText(),
                    new Timestamp(System.currentTimeMillis()),
                    produto.getId(),
                    1,
                    1
            );

            Estoque.registrarMovimentacao(m);
            JOptionPane.showMessageDialog(this, "Movimentação registrada com sucesso!");
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro:\n" + e.getMessage());
        }
    }
}
