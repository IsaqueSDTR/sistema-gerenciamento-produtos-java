package br.com.JavaProductManagementSystem.produtos.controller;

import br.com.JavaProductManagementSystem.produtos.enums.MenuOpcao;
import br.com.JavaProductManagementSystem.produtos.exception.ProdutoInvalidoException;
import br.com.JavaProductManagementSystem.produtos.exception.RecursoNaoEncontradoException;
import br.com.JavaProductManagementSystem.produtos.model.Categoria;
import br.com.JavaProductManagementSystem.produtos.model.Produto;
import br.com.JavaProductManagementSystem.produtos.service.ProdutoService;
import br.com.JavaProductManagementSystem.produtos.service.CategoriaService;
import br.com.JavaProductManagementSystem.produtos.view.CategoriaView;
import br.com.JavaProductManagementSystem.produtos.view.ProdutoView;

import javax.swing.*;
import java.util.List;

public class MenuController {

    public static void executar(MenuOpcao opcao) {

        try {

            switch (opcao) {

                case CADASTRAR_CATEGORIA -> cadastrarCategoria();
                case CADASTRAR_PRODUTO -> cadastrarProduto();
                case ALTERAR_PRODUTO -> alterarProduto();
                case DELETAR_PRODUTO -> deletarProduto();
                case CONSULTAR_PRODUTO_POR_NOME -> consultarProdutoPorNome();
                case CONSULTAR_PRODUTO_POR_ID -> consultarProdutoPorId();
                case CONSULTAR_CATEGORIA_POR_NOME -> consultarCategoriaPorNome();
                case LISTAR_PRODUTOS_POR_CATEGORIA -> buscarProdutosPorCategoria();
                case ENCERRAR_SISTEMA -> encerrarSistema();
            }

        } catch (ProdutoInvalidoException e) {
            erro("Erro de validação: " + e.getMessage());

        } catch (RecursoNaoEncontradoException e) {
            aviso(e.getMessage());

        } catch (Exception e) {
            erro("Erro inesperado: " + e.getMessage());
        }
    }

    // =========================
    // 📦 PRODUTO
    // =========================

    private static void cadastrarProduto() {
        Produto produto = ProdutoView.form(new Produto());

        if (produto == null) return;

        ProdutoService.salvar(produto);
        sucesso("Produto cadastrado com sucesso!");
    }

    private static void alterarProduto() {

        List<Produto> produtos = ProdutoService.listarTodos();

        if (listaVazia(produtos, "Nenhum produto cadastrado!")) return;

        Produto produto = ProdutoView.selectFromList(produtos);

        if (produto == null) return;

        ProdutoView.update(produto);
        ProdutoService.atualizar(produto);

        sucesso("Produto atualizado com sucesso!");
    }

    private static void deletarProduto() {

        Produto produto = selecionarProduto("Nenhum produto cadastrado!");

        if (produto == null) return;

        int confirmacao = JOptionPane.showConfirmDialog(
                null,
                "Tem certeza que deseja excluir?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacao == JOptionPane.YES_OPTION) {
            ProdutoService.deletar(produto.getId());
            sucesso("Produto excluído!");
        }
    }

    private static void consultarProdutoPorNome() {
        String nome = JOptionPane.showInputDialog(
                null,
                "Digite o nome do produto:",
                "Busca",
                JOptionPane.QUESTION_MESSAGE
        );

        if (nome == null || nome.isBlank()) return;

        List<Produto> produtos = ProdutoService.buscarPorNome(nome);

        if (listaVazia(produtos, "Nenhum produto encontrado!")) return;

        Produto selecionado = ProdutoView.selectFromList(produtos);

        if (selecionado != null) {
            ProdutoView.show(selecionado);
        }
    }

    private static void buscarProdutosPorCategoria() {
        Categoria categoria = CategoriaView.select();

        if (categoria == null) return;

        List<Produto> produtos = ProdutoService.buscarPorCategoria(categoria);

        if (listaVazia(produtos, "Nenhum produto encontrado!")) return;

        Produto selecionado = ProdutoView.selectFromList(produtos);

        if (selecionado != null) {
            ProdutoView.show(selecionado);
        }
    }

    private static void consultarProdutoPorId() {

        Long id = lerId("Digite o ID:");

        if (id == null) return;

        Produto produto = ProdutoService.buscarPorId(id);

        ProdutoView.show(produto);
    }

    // =========================
    // 🏷️ CATEGORIA
    // =========================

    private static void cadastrarCategoria() {
        Categoria categoria = CategoriaView.form(new Categoria());

        if (categoria == null) return;

        CategoriaService.salvar(categoria);
        sucesso("Categoria cadastrada com sucesso!");
    }

    private static Produto selecionarProduto(String msgVazio) {
        List<Produto> produtos = ProdutoService.listarTodos();

        if (listaVazia(produtos, msgVazio)) return null;

        return ProdutoView.selectFromList(produtos);
    }
    private static void consultarCategoriaPorNome() {
        Categoria categoria = CategoriaView.buscarPorNome();

        if (categoria == null) return;

        aviso("ID: " + categoria.getId() +
                "\nNome: " + categoria.getNome());
    }

    // =========================
    // 🚪 SISTEMA
    // =========================

    private static void encerrarSistema() {
        aviso("Sistema encerrado!");
        System.exit(0);
    }

    // =========================
    // 🔧 HELPERS
    // =========================

    private static Long lerId(String mensagem) {
        String input = JOptionPane.showInputDialog(mensagem);

        if (input == null || input.isBlank()) return null;

        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            erro("ID inválido!");
            return null;
        }
    }

    private static boolean listaVazia(List<?> lista, String msg) {
        if (lista == null || lista.isEmpty()) {
            aviso(msg);
            return true;
        }
        return false;
    }

    private static void aviso(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Aviso", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void erro(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    private static void sucesso(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Sucesso", JOptionPane.PLAIN_MESSAGE);
    }
}