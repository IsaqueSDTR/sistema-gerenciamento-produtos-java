package br.com.JavaProductManagementSystem.produtos.model;

import java.util.Objects;

public class Categoria {

    private Long id;
    private String nome;

    public Categoria() {
    }

    public Categoria(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Categoria(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public Categoria setId(Long id) {
        this.id = id;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public Categoria setNome(String nome) {
        this.nome = nome;
        return this;
    }

    @Override
    public String toString() {
        return nome != null ? nome.toUpperCase() : "CATEGORIA SEM NOME";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Categoria categoria)) return false;

        // 🔥 padrão profissional
        if (id != null && categoria.id != null) {
            return Objects.equals(id, categoria.id);
        }

        return Objects.equals(nome, categoria.nome);
    }

    @Override
    public int hashCode() {
        return id != null ? Objects.hash(id) : Objects.hash(nome);
    }
}