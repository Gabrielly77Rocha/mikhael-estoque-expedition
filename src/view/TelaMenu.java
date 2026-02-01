package view;

import javax.swing.*;
import java.awt.*;

public class TelaMenu extends JFrame {

    public TelaMenu() {

        setTitle("Menu Principal - Mikhael Estoque Expedition");
        setSize(350, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Menu Principal", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnCadastroProduto = new JButton("Cadastrar Produto");
        JButton btnMovimentacao = new JButton("Movimentações");
        JButton btnProdutosEstoque = new JButton("Produtos em Estoque");
        JButton btnPosicaoEstoque = new JButton("Posição de Estoque");
        JButton btnInventario = new JButton("Inventário");
        JButton btnClientes = new JButton("Clientes");
        JButton btnSair = new JButton("Sair");

        btnCadastroProduto.addActionListener(e -> {
            new TelaCadastroProduto();
            dispose();
        });

        btnMovimentacao.addActionListener(e -> {
            new TelaMovimentacao();
            dispose();
        });

        btnProdutosEstoque.addActionListener(e -> {
            new TelaProdutosEstoque();
            dispose();
        });

        btnPosicaoEstoque.addActionListener(e -> {
            new TelaPosicaoEstoque();
            dispose();
        });

        btnInventario.addActionListener(e -> {
            new TelaInventario();
            dispose();
        });

        btnClientes.addActionListener(e -> {
            new TelaClientes();
            dispose();
        });

        btnSair.addActionListener(e -> System.exit(0));

        JPanel painel = new JPanel(new GridLayout(7, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(btnCadastroProduto);
        painel.add(btnMovimentacao);
        painel.add(btnProdutosEstoque);
        painel.add(btnPosicaoEstoque);
        painel.add(btnInventario);
        painel.add(btnClientes);
        painel.add(btnSair);

        add(titulo, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);

        setVisible(true);
    }
}
