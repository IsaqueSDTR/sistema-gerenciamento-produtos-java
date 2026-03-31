package br.com.JavaProductManagementSystem.produtos.view;

import br.com.JavaProductManagementSystem.produtos.enums.MenuOpcao;

import javax.swing.*;

public class OpcaoView {

    public static MenuOpcao selecionarOpcao() {

        MenuOpcao opcao = (MenuOpcao) JOptionPane.showInputDialog(
                null,
                "Selecione uma opção:",
                "Menu Principal",
                JOptionPane.QUESTION_MESSAGE,
                null,
                MenuOpcao.values(),
                MenuOpcao.values()[0]
        );

        if (opcao == null) {

            int confirmacao = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja realmente encerrar o sistema?",
                    "Confirmação",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacao == JOptionPane.YES_OPTION) {
                return MenuOpcao.ENCERRAR_SISTEMA;
            } else {
                return selecionarOpcao();
            }
        }

        return opcao;
    }
}