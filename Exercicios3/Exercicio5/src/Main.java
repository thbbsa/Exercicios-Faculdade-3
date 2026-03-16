import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        char opcao;
        double num1, num2;

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        num1 = entrada.nextDouble();
        System.out.print("Digite o segundo número: ");
        num2 = entrada.nextDouble();

        System.out.print("Escolha a operação (M-Média, S-Soma, P-Produto, D-Divisão): ");
        opcao = entrada.next().charAt(0);

        switch (opcao) {
            case 'M':
                System.out.println("A média é: " + ((num1 + num2) / 2));
                break;
            case 'S':
                double soma;

                if (num1 > num2) {
                    soma = num1 + num2;
                    System.out.println("A soma do maior para o menor é: " + soma);
                } else {
                    soma = num2 + num1;
                    System.out.println("A soma do maior para o menor é: " + soma);
                }
                break;
            case 'P':
                double produto = num1 * num2;
                System.out.println("produto entre os numeros digitados é: " + produto);
                break;
            case 'D':
                if (num2 != 0) {
                    System.out.println("A divisão é: " + (num1 / num2));
                } else {
                    System.out.println("Erro: Não é possível dividir por zero.");
                }
                break;
            default:
                System.out.println("Opção inválida!");
        }

        entrada.close();
    }
}