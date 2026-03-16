import java.util.Scanner;

// Exercicio 4: Thiago Barbosa De Oliveira

public class Main {
    public static void main(String[] args) {
        double salario;
        char plano;

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o seu salário: ");
        salario = entrada.nextDouble();
        System.out.print("Digite o seu plano (A/B/C): ");
        plano = entrada.next().charAt(0);

        double salarioFinal;
        double desconto;

        switch (plano) {
            case 'A':
                desconto = salario * 0.10;
                salarioFinal = salario + desconto;
                System.out.println("Seu novo salário é " + salarioFinal);
                break;
            case 'B':
                desconto = salario * 0.15;
                salarioFinal = salario + desconto;
                System.out.println("Seu novo salário é " + salarioFinal);
                break;
            case 'C':
                desconto = salario * 0.20;
                salarioFinal = salario + desconto;
                System.out.println("Seu novo salário é " + salarioFinal);
                break;
        }

        entrada.close();
    }
}