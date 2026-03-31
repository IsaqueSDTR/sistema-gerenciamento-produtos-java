package br.com.JavaProductManagementSystem.produtos;

import br.com.JavaProductManagementSystem.produtos.enums.MenuOpcao;
import br.com.JavaProductManagementSystem.produtos.view.OpcaoView;
import br.com.JavaProductManagementSystem.produtos.controller.MenuController;

public class ProdutoApplication {

    public static void main(String[] args) {

        MenuOpcao opcao = null;

        do {
            try {

                opcao = OpcaoView.selecionarOpcao();

                if (opcao == null) {
                    opcao = MenuOpcao.ENCERRAR_SISTEMA;
                }

                MenuController.executar(opcao);

            } catch (Exception e) {

                System.out.println("Erro: " + e.getMessage());

                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Erro",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );

                continue;
            }

        } while (opcao != MenuOpcao.ENCERRAR_SISTEMA);
    }
}