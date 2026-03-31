package br.com.JavaProductManagementSystem.produtos.service;

import br.com.JavaProductManagementSystem.produtos.exception.ProdutoInvalidoException;
import br.com.JavaProductManagementSystem.produtos.exception.RecursoNaoEncontradoException;
import br.com.JavaProductManagementSystem.produtos.model.Categoria;
import br.com.JavaProductManagementSystem.produtos.model.Produto;
import br.com.JavaProductManagementSystem.produtos.repository.ProdutoRepository;

import java.math.BigDecimal;
import java.util.List;

public class ProdutoService {

    // =========================
    // 💾 SALVAR
    // =========================
    public static void salvar(Produto produto) {
        validar(produto);
        normalizar(produto);
        ProdutoRepository.save(produto);
    }

    // =========================
    // 🔍 BUSCAR POR ID
    // =========================
    public static Produto buscarPorId(Long id) {
        validarId(id);
        return buscarOuFalhar(id);
    }

    // =========================
    // 📋 LISTAR
    // =========================
    public static List<Produto> listarTodos() {
        return ProdutoRepository.findAll();
    }

    // =========================
    // ❌ DELETAR
    // =========================
    public static void deletar(Long id) {
        validarId(id);
        buscarOuFalhar(id);
        ProdutoRepository.delete(id);
    }

    // =========================
    // 🔎 BUSCAS
    // =========================
    public static List<Produto> buscarPorNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new ProdutoInvalidoException("Nome para busca não pode ser vazio");
        }

        return ProdutoRepository.findByNome(nome.trim().toLowerCase());
    }

    public static List<Produto> buscarPorCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new ProdutoInvalidoException("Categoria não pode ser nula");
        }

        return ProdutoRepository.findByCategoria(categoria);
    }

    // =========================
    // ✏️ ATUALIZAR
    // =========================
    public static void atualizar(Produto produto) {
        validar(produto);

        if (produto.getId() == null) {
            throw new ProdutoInvalidoException("ID do produto é obrigatório para atualização");
        }

        buscarOuFalhar(produto.getId());

        normalizar(produto);

        ProdutoRepository.update(produto);
    }

    // =========================
    // 🔒 PRIVADOS
    // =========================

    private static Produto buscarOuFalhar(Long id) {
        Produto produto = ProdutoRepository.findById(id);

        if (produto == null) {
            throw new RecursoNaoEncontradoException(
                    "Produto não encontrado para o ID: " + id
            );
        }

        return produto;
    }

    private static void validar(Produto produto) {

        if (produto == null) {
            throw new ProdutoInvalidoException("Produto não pode ser nulo");
        }

        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new ProdutoInvalidoException("Nome do produto é obrigatório");
        }

        if (produto.getDescricao() == null || produto.getDescricao().isBlank()) {
            throw new ProdutoInvalidoException("Descrição é obrigatória");
        }

        if (produto.getCategoria() == null) {
            throw new ProdutoInvalidoException("Categoria é obrigatória");
        }

        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ProdutoInvalidoException("Preço deve ser maior que zero");
        }
    }

    private static void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new ProdutoInvalidoException("ID inválido");
        }
    }

    private static void normalizar(Produto produto) {
        produto.setNome(produto.getNome().trim());
        produto.setDescricao(produto.getDescricao().trim());
    }
}