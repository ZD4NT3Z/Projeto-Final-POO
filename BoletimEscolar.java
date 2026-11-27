import java.util.Scanner;

public class BoletimEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MINI BOLETIM ESCOLAR ===");

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        // Calcula a média das duas notas
        double media = (nota1 + nota2) / 2;

        System.out.println("\nMédia: " + media);

        // Verifica se a média é maior ou igual a 7
        if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Recuperação");
        }

        scanner.close();
    }
}
