package br.com.JavaProductManagementSystem.produtos.repository;

import br.com.JavaProductManagementSystem.produtos.config.ConnectionFactory;
import br.com.JavaProductManagementSystem.produtos.model.Categoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepository {

    // =========================
    // 💾 INSERT
    // =========================
    public static Categoria save(Categoria categoria) {

        String sql = "INSERT INTO categoria (nome) VALUES (?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {

            stmt.setString(1, categoria.getNome());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                categoria.setId(rs.getLong(1));
            }

            return categoria;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar categoria", e);
        }
    }

    // =========================
    // 🔄 UPDATE
    // =========================
    public static void update(Categoria categoria) {

        String sql = "UPDATE categoria SET nome = ? WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, categoria.getNome());
            stmt.setLong(2, categoria.getId());

            int linhas = stmt.executeUpdate();

            if (linhas == 0) {
                throw new RuntimeException("Categoria não encontrada para atualização");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar categoria", e);
        }
    }

    // =========================
    // 🔍 FIND BY ID
    // =========================
    public static Categoria findById(Long id) {

        String sql = "SELECT * FROM categoria WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapearCategoria(rs);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categoria por ID", e);
        }
    }

    // =========================
    // 🔍 FIND BY NOME
    // =========================
    public static List<Categoria> findByNome(String nome) {

        if (nome == null || nome.isBlank()) {
            return new ArrayList<>();
        }

        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT * FROM categoria WHERE LOWER(nome) LIKE LOWER(?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearCategoria(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar categorias por nome", e);
        }

        return lista;
    }

    // =========================
    // 📋 FIND ALL
    // =========================
    public static List<Categoria> findAll() {

        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT * FROM categoria";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {
                lista.add(mapearCategoria(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar categorias", e);
        }

        return lista;
    }

    // =========================
    // ❌ DELETE
    // =========================
    public static void delete(Long id) {

        String sql = "DELETE FROM categoria WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setLong(1, id);

            int linhas = stmt.executeUpdate();

            if (linhas == 0) {
                throw new RuntimeException("Categoria não encontrada para exclusão");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar categoria", e);
        }
    }

    // =========================
    // 🔁 MAPPER
    // =========================
    private static Categoria mapearCategoria(ResultSet rs) throws SQLException {

        Categoria c = new Categoria();
        c.setId(rs.getLong("id"));
        c.setNome(rs.getString("nome"));

        return c;
    }
}