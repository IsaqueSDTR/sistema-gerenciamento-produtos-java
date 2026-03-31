package br.com.JavaProductManagementSystem.produtos.repository;

import br.com.JavaProductManagementSystem.produtos.config.ConnectionFactory;
import br.com.JavaProductManagementSystem.produtos.model.Categoria;
import br.com.JavaProductManagementSystem.produtos.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoRepository {

    // =========================
    // 💾 INSERT
    // =========================
    public static Produto save(Produto produto) {

        String sql = "INSERT INTO produto (nome, descricao, preco, data_cadastro, categoria_id) VALUES (?, ?, ?, ?, ?)";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setTimestamp(4, Timestamp.valueOf(produto.getDataDeCadastro()));
            stmt.setLong(5, produto.getCategoria().getId());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                produto.setId(rs.getLong(1));
            }

            return produto;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar produto", e);
        }
    }

    // =========================
    // 🔄 UPDATE
    // =========================
    public static void update(Produto produto) {

        String sql = """
                UPDATE produto
                SET nome = ?, descricao = ?, preco = ?, categoria_id = ?
                WHERE id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setLong(4, produto.getCategoria().getId());
            stmt.setLong(5, produto.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto", e);
        }
    }

    // =========================
    // 🔍 FIND BY ID
    // =========================
    public static Produto findById(Long id) {

        String sql = """
                SELECT p.id, p.nome, p.descricao, p.preco, p.data_cadastro,
                       c.id AS categoria_id, c.nome AS categoria_nome
                FROM produto p
                JOIN categoria c ON p.categoria_id = c.id
                WHERE p.id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapearProduto(rs);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto por ID", e);
        }
    }

    // =========================
    // 🔍 FIND BY NOME
    // =========================
    public static List<Produto> findByNome(String nome) {

        List<Produto> lista = new ArrayList<>();

        String sql = """
                SELECT p.id, p.nome, p.descricao, p.preco, p.data_cadastro,
                       c.id AS categoria_id, c.nome AS categoria_nome
                FROM produto p
                JOIN categoria c ON p.categoria_id = c.id
                WHERE p.nome LIKE ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, "%" + nome + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produtos por nome", e);
        }

        return lista;
    }

    // =========================
    // 🔍 FIND BY CATEGORIA
    // =========================
    public static List<Produto> findByCategoria(Categoria categoria) {

        List<Produto> lista = new ArrayList<>();

        String sql = """
                SELECT p.id, p.nome, p.descricao, p.preco, p.data_cadastro,
                       c.id AS categoria_id, c.nome AS categoria_nome
                FROM produto p
                JOIN categoria c ON p.categoria_id = c.id
                WHERE c.id = ?
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setLong(1, categoria.getId());

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produtos por categoria", e);
        }

        return lista;
    }

    // =========================
    // 📋 FIND ALL
    // =========================
    public static List<Produto> findAll() {

        List<Produto> lista = new ArrayList<>();

        String sql = """
                SELECT p.id, p.nome, p.descricao, p.preco, p.data_cadastro,
                       c.id AS categoria_id, c.nome AS categoria_nome
                FROM produto p
                JOIN categoria c ON p.categoria_id = c.id
                """;

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {
                lista.add(mapearProduto(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos", e);
        }

        return lista;
    }

    // =========================
    // ❌ DELETE
    // =========================
    public static void delete(Long id) {

        String sql = "DELETE FROM produto WHERE id = ?";

        try (
                Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setLong(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas == 0) {
                throw new RuntimeException("Produto não encontrado para exclusão");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar produto", e);
        }
    }

    // =========================
    // 🔁 MAPPER (EVITA DUPLICAÇÃO)
    // =========================
    private static Produto mapearProduto(ResultSet rs) throws SQLException {

        Categoria categoria = new Categoria();
        categoria.setId(rs.getLong("categoria_id"));
        categoria.setNome(rs.getString("categoria_nome"));

        Produto p = new Produto();
        p.setId(rs.getLong("id"));
        p.setNome(rs.getString("nome"));
        p.setDescricao(rs.getString("descricao"));
        p.setPreco(rs.getBigDecimal("preco"));

        Timestamp ts = rs.getTimestamp("data_cadastro");
        if (ts != null) {
            p.setDataDeCadastro(ts.toLocalDateTime());
        }

        p.setCategoria(categoria);

        return p;
    }
}