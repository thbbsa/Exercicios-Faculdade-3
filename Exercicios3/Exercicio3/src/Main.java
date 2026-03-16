// Exercicio 3: Thiago Barbosa De Oliveira

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        char periodo;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o seu periodo (M/V/N): ");
        periodo = entrada.next().charAt(0);

        switch (periodo) {
            case 'M':
                System.out.println("Bom dia!");
                break;
            case 'V':
                System.out.println("Boa tarde!");
                break;
            case 'N':
                System.out.println("Boa noite!");
                break;
            default:
                System.out.println("Período inválido");
        }

        entrada.close();
    }
}