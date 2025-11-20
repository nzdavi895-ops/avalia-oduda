import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaEscolar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n==============================");
            System.out.println("     SISTEMA ESCOLAR 2.0");
            System.out.println("==============================");
            System.out.println("1 - Cadastrar notas do aluno");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = lerInt(scanner);

            if (opcao == 1) {
                calcularNotas(scanner);
            } else if (opcao == 2) {
                System.out.println("Saindo... Até logo!");
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }

    public static void calcularNotas(Scanner scanner) {

        System.out.print("\nNome do aluno: ");
        String nome = scanner.nextLine();

        double[] notas = new double[8];

        for (int i = 0; i < notas.length; i++) {
            notas[i] = lerNota(scanner, i + 1);
        }

        double[] bimestres = {
            (notas[0] + notas[1]) / 2,
            (notas[2] + notas[3]) / 2,
            (notas[4] + notas[5]) / 2,
            (notas[6] + notas[7]) / 2
        };

        double[] semestres = {
            (bimestres[0] + bimestres[1]) / 2,
            (bimestres[2] + bimestres[3]) / 2
        };

        double mediaFinal = (semestres[0] + semestres[1]) / 2;

        String situacao = (mediaFinal >= 7) ? "APROVADO ✅" :
                          (mediaFinal >= 5) ? "RECUPERAÇÃO ⚠️" :
                          "REPROVADO ❌";

        System.out.println("\n===== BOLETIM FINAL =====");
        System.out.println("Aluno: " + nome);

        for (int i = 0; i < bimestres.length; i++) {
            System.out.printf("%dº Bimestre: %.2f%n", i + 1, bimestres[i]);
        }

        for (int i = 0; i < semestres.length; i++) {
            System.out.printf("%dº Semestre: %.2f%n", i + 1, semestres[i]);
        }

        System.out.printf("Média Final: %.2f%n", mediaFinal);
        System.out.println("Situação: " + situacao);
    }

    // Lê inteiro com validação
    public static int lerInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }

    // Lê nota com validação
    public static double lerNota(Scanner scanner, int numero) {
        while (true) {
            try {
                System.out.print("Digite a nota " + numero + " (0 a 10): ");
                double nota = Double.parseDouble(scanner.nextLine());

                if (nota >= 0 && nota <= 10) {
                    return nota;
                }
                System.out.println("Erro: a nota deve ser entre 0 e 10.");

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite número válido (ex: 8.5).");
            }
        }
    }
}
