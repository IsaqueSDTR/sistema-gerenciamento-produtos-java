package br.com.JavaProductManagementSystem.produtos.view;

import br.com.JavaProductManagementSystem.produtos.model.Categoria;
import br.com.JavaProductManagementSystem.produtos.model.Produto;

import javax.swing.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Arrays;
import java.util.Locale;

public class ProdutoView {

    // =========================
    // 📝 FORM
    // =========================
    public static Produto form(Produto produto) {

        produto = (produto == null) ? new Produto() : produto;

        Categoria categoria;

        do {
            categoria = CategoriaView.select();

            if (categoria == null) {
                int opcao = JOptionPane.showConfirmDialog(
                        null,
                        "Deseja cancelar a operação?",
                        "Confirmação",
                        JOptionPane.YES_NO_OPTION
                );

                if (opcao == JOptionPane.YES_OPTION) {
                    return null;
                }
            }

        } while (categoria == null);

        String nome;
        do {
            nome = JOptionPane.showInputDialog(
                    null,
                    "Informe o nome do produto:",
                    "Cadastro de Produto",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (nome == null) return null;

        } while (nome.isBlank());

        String descricao;
        do {
            descricao = JOptionPane.showInputDialog(
                    null,
                    "Informe a descrição do produto:",
                    "Cadastro de Produto",
                    JOptionPane.QUESTION_MESSAGE
            );
            if (descricao == null) return null;
        } while (descricao.isBlank());

        BigDecimal preco = null;

        while (preco == null || preco.signum() <= 0) {
            try {
                String input = JOptionPane.showInputDialog(
                        null,
                        "Informe o preço do produto:",
                        produto.getPreco() != null ? produto.getPreco().toString() : ""
                );

                if (input == null) return null;

                preco = new BigDecimal(input.replace(",", "."));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Preço inválido!");
            }
        }

        produto
                .setCategoria(categoria)
                .setNome(nome)
                .setDescricao(descricao)
                .setPreco(preco);
        if (produto.getId() == null) {
            produto.setDataDeCadastro(LocalDateTime.now());
        }

        return produto;
    }

    // =========================
    // 📋 SELECT
    // =========================
    public static Produto selectFromList(List<Produto> produtos) {

        if (produtos == null || produtos.isEmpty()) return null;

        String[] opcoes = new String[produtos.size()];

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            opcoes[i] = String.format(
                    "ID: %d - %s (%s)",
                    p.getId(),
                    p.getNome(),
                    formatoMoeda.format(p.getPreco())
            );
        }

        String escolha = (String) JOptionPane.showInputDialog(
                null,
                "Selecione um produto:",
                "Produtos",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        if (escolha == null) {
            return null;
        }

        int index = Arrays.asList(opcoes).indexOf(escolha);

        if (index < 0) {
            JOptionPane.showMessageDialog(null, "Erro ao selecionar produto.");
            return null;
        }

        return produtos.get(index);
    }

    // =========================
    // ✏️ UPDATE
    // =========================
    public static void update(Produto produto) {
        Produto atualizado = form(produto);

        if (atualizado != null) {
            sucesso(atualizado);
            show(atualizado);
        }
    }

    // =========================
    // 📄 SHOW
    // =========================
    public static void show(Produto p) {

        if (p == null) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
            return;
        }

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        String texto = String.format(
                "PRODUTO: %s\nDESCRIÇÃO: %s\nCATEGORIA: %s\nPREÇO: %s",
                p.getNome(),
                p.getDescricao(),
                p.getCategoria().getNome(),
                formatoMoeda.format(p.getPreco())
        );

        JOptionPane.showMessageDialog(null, texto);
    }

    // =========================
    // ✅ SUCESSO
    // =========================
    public static void sucesso(Produto produto) {
        JOptionPane.showMessageDialog(null,
                "Produto " + produto.getNome() + " salvo com sucesso!");
    }
}