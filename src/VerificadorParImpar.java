import java.util.Scanner;

/**
 * Verificador de paridade da soma de dois valores inteiros.
 */
public class VerificadorParImpar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe o primeiro valor: ");
        int valor1 = entrada.nextInt();

        System.out.print("Informe o segundo valor: ");
        int valor2 = entrada.nextInt();

        int soma = valor1 + valor2;

        if (soma % 2 == 0) {
            System.out.println("\nA soma (" + soma + ") resulta em um número PAR.");
        } else {
            System.out.println("\nA soma (" + soma + ") resulta em um número ÍMPAR.");
        }

        entrada.close();
    }
}
