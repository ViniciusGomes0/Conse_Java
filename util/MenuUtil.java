package util;

public class MenuUtil {

    public static void exibirBoasVindas() {
        System.out.println("------------------------------------");
        System.out.println("   CONCESSIONÁRIA DE VEÍCULOS   ");
        System.out.println("------------------------------------");
    }

    public static void exibirMenu() {
        System.out.println("\nEscolha uma opção:");
        System.out.println("[1] Vender carro");
        System.out.println("[2] Comprar carro");
        System.out.println("[3] Listar estoque");
        System.out.println("[0] Sair");
        System.out.print("Opção: ");
    }
}
