package tarefacolevatirec;
import java.util.Scanner;
public class tarefapilhas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FatController fat = new FatController();
        int numero;

        do {
            System.out.print("Digite um número de 0 a 10: ");
            numero = sc.nextInt();

            if (numero < 0 || numero > 10) {
                System.out.println("Valor inválido! Digite novamente.");
            }

        } while (numero < 0 || numero > 10);

        long resultado = fat.fatorial(numero);

        System.out.println("Fatorial de " + numero + " = " + resultado);
    }
}