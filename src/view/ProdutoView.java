package view;

import model.Produto;
import model.ProdutoAlimenticio;
import model.ProdutoEletronico;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ProdutoView {
    private Scanner scanner = new Scanner(System.in);

    public int menu() {
        System.out.println("\n----- GERENCIAMENTO DE PRODUTOS -----");
        System.out.println("1 - Criar Produto Eletrónico");
        System.out.println("2 - Criar Produto Alimentício");
        System.out.println("3 - Listar Produtos");
        System.out.println("4 - Atualizar Produto");
        System.out.println("5 - Exclur Produto");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: \n");

        return scanner.nextInt();
    }

    public ProdutoEletronico criarProdutoEletronico () {
        scanner.nextLine();
        System.out.println("Nome do eletronico: ");
        String nome = scanner.nextLine();
        System.out.println("Preço: ");
        Double preco = scanner.nextDouble();
        System.out.println("Garantia (meses): ");
        int garantia = scanner.nextInt();
        return new ProdutoEletronico(0,nome, preco, garantia);
    }

    public ProdutoAlimenticio criarProdutoAlimenticio () {
        scanner.nextLine();
        System.out.println("Nome do alimento: ");
        String nome = scanner.nextLine();
        System.out.println("Preço: ");
        Double preco = scanner.nextDouble();
        scanner.nextLine();
        LocalDate validade = null;
        while (validade == null) {
            System.out.println("Data de validade (yyyy-MM-dd): ");
            String dataStr = scanner.nextLine();
            try {
                validade = LocalDate.parse(dataStr);
            }catch (DateTimeParseException e) {
                System.out.println("Data inválida, tente novamente.");
            }
        }
        return new ProdutoAlimenticio(0, nome, preco, validade);
    }


    public void mostrarProdutos(Iterable<Produto> produtos) {
        if (!produtos.iterator().hasNext()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        System.out.println("\nProdutos cadastrados:");
        for (Produto p : produtos) {
            p.mostrarDetalhes();
        }
    }

    public int lerId() {
        System.out.print("Digite o ID do produto: ");
        return scanner.nextInt();
    }

    public ProdutoEletronico lerProdutoEletronicoExistente(int id) {
        scanner.nextLine();
        System.out.print("Novo nome do eletrônico: ");
        String nome = scanner.nextLine();
        System.out.print("Novo preço: ");
        double preco = scanner.nextDouble();
        System.out.print("Nova garantia (meses): ");
        int garantia = scanner.nextInt();
        return new ProdutoEletronico(id, nome, preco, garantia);
    }

    public ProdutoAlimenticio lerProdutoAlimenticioExistente(int id) {
        scanner.nextLine();
        System.out.print("Novo nome do alimentício: ");
        String nome = scanner.nextLine();
        System.out.print("Novo preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        LocalDate validade = null;
        while (validade == null) {
            System.out.print("Nova data de validade (aaaa-mm-dd): ");
            String dataStr = scanner.nextLine();
            try {
                validade = LocalDate.parse(dataStr);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida, tente novamente.");
            }
        }
        return new ProdutoAlimenticio(id, nome, preco, validade);
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

}
