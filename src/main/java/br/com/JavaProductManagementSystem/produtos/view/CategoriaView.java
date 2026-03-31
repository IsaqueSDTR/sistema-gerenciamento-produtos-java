package br.com.JavaProductManagementSystem.produtos.view;

import br.com.JavaProductManagementSystem.produtos.model.Categoria;
import br.com.JavaProductManagementSystem.produtos.repository.CategoriaRepository;
import java.util.List;
import javax.swing.*;
import java.util.Arrays;

public class CategoriaView {

    public static Categoria select() {

        Categoria[] lista = CategoriaRepository.findAll().toArray(new Categoria[0]);

        if (lista.length == 0) {
            JOptionPane.showMessageDialog(null, "Nenhuma categoria cadastrada!");
            return null;
        }

        return (Categoria) JOptionPane.showInputDialog(
                null,
                "Selecione uma categoria",
                "Categorias",
                JOptionPane.QUESTION_MESSAGE,
                null,
                lista,
                lista[0]
        );
    }

    public static Categoria buscarPorNome() {

        String nome = JOptionPane.showInputDialog(
                null,
                "Digite o nome da categoria:",
                "Busca de Categoria",
                JOptionPane.QUESTION_MESSAGE
        );

        if (nome == null || nome.isBlank()) return null;

        List<Categoria> categorias = CategoriaRepository.findByNome(nome);

        if (categorias.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma categoria encontrada!");
            return null;
        }

        String[] opcoes = new String[categorias.size()];

        for (int i = 0; i < categorias.size(); i++) {
            Categoria c = categorias.get(i);

            opcoes[i] = String.format(
                    "ID: %d - %s",
                    c.getId(),
                    c.getNome()
            );
        }

        String escolha = (String) JOptionPane.showInputDialog(
                null,
                "Selecione a categoria:",
                "Resultados",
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
            JOptionPane.showMessageDialog(null, "Erro ao selecionar categoria.");
            return null;
        }

        return categorias.get(index);
    }

    public static void sucesso(Categoria categoria) {
        JOptionPane.showMessageDialog(
                null,
                "Categoria '" + categoria.getNome() + "' salva com sucesso!"
        );
    }

    public static Categoria form(Categoria categoria){

        String nome;

        do {
            nome = JOptionPane.showInputDialog(
                    null,
                    "Informe o nome da categoria",
                    categoria != null ? categoria.getNome() : ""
            );

            if (nome == null) return null;

            if (nome.isBlank()) {
                JOptionPane.showMessageDialog(null, "Nome não pode ser vazio!");
            }

        } while (nome.isBlank());

        return new Categoria(nome.trim());
    }
}
