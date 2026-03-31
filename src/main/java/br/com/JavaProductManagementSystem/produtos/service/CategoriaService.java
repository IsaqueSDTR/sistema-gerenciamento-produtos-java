package br.com.JavaProductManagementSystem.produtos.service;

import br.com.JavaProductManagementSystem.produtos.exception.RecursoNaoEncontradoException;
import br.com.JavaProductManagementSystem.produtos.exception.CategoriaInvalidaException;
import br.com.JavaProductManagementSystem.produtos.model.Categoria;
import br.com.JavaProductManagementSystem.produtos.repository.CategoriaRepository;

import java.util.List;

public class CategoriaService {

    // =========================
    // 💾 SALVAR
    // =========================
    public static void salvar(Categoria categoria) {
        validar(categoria);
        normalizar(categoria);

        if (existeCategoriaComMesmoNome(categoria.getNome(), null)) {
            throw new CategoriaInvalidaException("Já existe uma categoria com esse nome");
        }

        CategoriaRepository.save(categoria);
    }

    // =========================
    // 🔍 BUSCAR POR ID
    // =========================
    public static Categoria buscarPorId(Long id) {
        validarId(id);
        return buscarOuFalhar(id);
    }

    // =========================
    // 📋 LISTAR
    // =========================
    public static List<Categoria> listarTodas() {
        return CategoriaRepository.findAll();
    }

    // =========================
    // ❌ DELETAR
    // =========================
    public static void deletar(Long id) {
        validarId(id);
        buscarOuFalhar(id);
        CategoriaRepository.delete(id);
    }

    // =========================
    // 🔒 PRIVADOS
    // =========================

    private static void validar(Categoria categoria) {
        if (categoria == null) {
            throw new CategoriaInvalidaException("Categoria não pode ser nula");
        }

        if (categoria.getNome() == null || categoria.getNome().isBlank()) {
            throw new CategoriaInvalidaException("Nome da categoria é obrigatório");
        }
    }

    private static void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new CategoriaInvalidaException("ID inválido");
        }
    }

    private static Categoria buscarOuFalhar(Long id) {
        Categoria categoria = CategoriaRepository.findById(id);

        if (categoria == null) {
            throw new RecursoNaoEncontradoException(
                    "Categoria não encontrada para o ID: " + id
            );
        }

        return categoria;
    }

    private static void normalizar(Categoria categoria) {
        categoria.setNome(categoria.getNome().trim().toUpperCase());
    }

    public static void atualizar(Categoria categoria) {
        validar(categoria);

        if (categoria.getId() == null) {
            throw new CategoriaInvalidaException("ID obrigatório para atualização");
        }

        buscarOuFalhar(categoria.getId());

        normalizar(categoria);

        if (existeCategoriaComMesmoNome(categoria.getNome(), categoria.getId())) {
            throw new CategoriaInvalidaException("Já existe uma categoria com esse nome");
        }

        CategoriaRepository.update(categoria);
    }

    private static boolean existeCategoriaComMesmoNome(String nome, Long idIgnorar) {
        List<Categoria> categorias = CategoriaRepository.findAll();

        return categorias.stream()
                .anyMatch(c ->
                        c.getNome().equals(nome) &&
                        (idIgnorar == null || !c.getId().equals(idIgnorar))
        );
    }
}