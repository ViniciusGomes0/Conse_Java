package service;

import model.Carro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EstoqueService {

    private List<Carro> estoque = new ArrayList<>();

    public EstoqueService() {
        // Carros pré-cadastrados (marcas famosas)
        estoque.add(new Carro("Honda", "Civic", 2020, 95000));
        estoque.add(new Carro("Toyota", "Corolla", 2021, 105000));
        estoque.add(new Carro("Volkswagen", "Golf", 2019, 89000));
        estoque.add(new Carro("Chevrolet", "Onix", 2022, 72000));
        estoque.add(new Carro("BMW", "320i", 2020, 175000));
    }

    public void venderCarro(Scanner scanner) {
        System.out.println("\n===== ÁREA DE VENDA =====");

        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Ano: ");
        int ano = scanner.nextInt();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        estoque.add(new Carro(marca, modelo, ano, preco));

        System.out.println("\nCarro adicionado ao estoque com sucesso!");
    }

    public void comprarCarro(Scanner scanner) {
        System.out.println("\n===== ÁREA DE COMPRA =====");
        System.out.print("Informe a marca desejada: ");
        String marcaBusca = scanner.nextLine();

        boolean encontrado = false;

        for (Carro carro : estoque) {
            if (carro.getMarca().equalsIgnoreCase(marcaBusca)) {
                System.out.println(carro);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum veículo encontrado dessa marca.");
        }
    }

    public void listarCarros() {
        System.out.println("\n===== ESTOQUE DISPONÍVEL =====");

        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }

        for (Carro carro : estoque) {
            System.out.println(carro);
        }
    }
}
