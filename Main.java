import service.EstoqueService;
import util.MenuUtil;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EstoqueService estoque = new EstoqueService();

        MenuUtil.exibirBoasVindas();

        int opcao;
        do {
            MenuUtil.exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    estoque.venderCarro(scanner);
                    break;

                case 2:
                    estoque.comprarCarro(scanner);
                    break;

                case 3:
                    estoque.listarCarros();
                    break;

                case 0:
                    System.out.println("\nSistema encerrado. Obrigado pela visita!");
                    break;

                default:
                    System.out.println("\nOpção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
