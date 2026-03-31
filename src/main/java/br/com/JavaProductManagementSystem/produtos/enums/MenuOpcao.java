package br.com.JavaProductManagementSystem.produtos.enums;

public enum MenuOpcao {

    CADASTRAR_CATEGORIA(1, "Cadastrar Categoria"),
    CADASTRAR_PRODUTO(2, "Cadastrar Produto"),
    ALTERAR_PRODUTO(3, "Alterar Produto"),
    DELETAR_PRODUTO(4, "Deletar Produto"),
    CONSULTAR_PRODUTO_POR_NOME(5, "Consultar Produto por Nome"),
    LISTAR_PRODUTOS_POR_CATEGORIA(6, "Listar Produtos por Categoria"),
    CONSULTAR_PRODUTO_POR_ID(7, "Consultar Produto por ID"),
    CONSULTAR_CATEGORIA_POR_NOME(8, "Consultar Categoria por Nome"),
    ENCERRAR_SISTEMA(9, "Encerrar Sistema");

    private final int id;
    private final String descricao;

    MenuOpcao(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return id + " - " + descricao.toUpperCase();
    }

    public static MenuOpcao fromId(int id) {
        for (MenuOpcao opcao : values()) {
            if (opcao.getId() == id) {
                return opcao;
            }
        }
        throw new IllegalArgumentException("Opção inválida: " + id);
    }
}