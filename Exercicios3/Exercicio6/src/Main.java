//Exercicio 6: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String codigo;
        int quantidade;
        double preco = 0;
        String produto = "";

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o codigo do produto: ");
        codigo = entrada.next();

        System.out.print("Digite a quantidade: ");
        quantidade = entrada.nextInt();

        switch (codigo) {
            case "100":
                produto = "Cachorro Quente";
                preco = 1.20;
                break;
            case "101":
                produto = "Bauru Simples";
                preco = 1.30;
                break;
            case "102":
                produto = "Bauru com Ovo";
                preco = 1.50;
                break;
            case "103":
                produto = "Hambúrguer";
                preco = 1.20;
                break;
            case "104":
                produto = "Cheeseburguer";
                preco = 1.30;
                break;
            case "105":
                produto = "Refrigerante";
                preco = 1.00;
                break;
            default:
                System.out.println("Código inválido!");
        }

        double total = preco * quantidade;

        System.out.println("\n--- Resumo do Pedido ---");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Total a pagar: R$ %.2f%n", total);

        entrada.close();
    }
}