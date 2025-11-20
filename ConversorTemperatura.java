import java.util.Scanner;

public class ConversorTemperatura {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n====== CONVERSOR DE TEMPERATURA ======");
            System.out.println("1 - Celsius → Fahrenheit / Kelvin");
            System.out.println("2 - Fahrenheit → Celsius / Kelvin");
            System.out.println("3 - Kelvin → Celsius / Fahrenheit");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1: {
                    System.out.print("\nDigite a temperatura em °C: ");
                    double c = scanner.nextDouble();
                    double f = (c * 9/5) + 32;
                    double k = c + 273.15;

                    System.out.println("Fahrenheit: " + f + " °F");
                    System.out.println("Kelvin: " + k + " K");
                    break;
                }

                case 2: {
                    System.out.print("\nDigite a temperatura em °F: ");
                    double f = scanner.nextDouble();
                    double c = (f - 32) * 5/9;
                    double k = c + 273.15;

                    System.out.println("Celsius: " + c + " °C");
                    System.out.println("Kelvin: " + k + " K");
                    break;
                }

                case 3: {
                    System.out.print("\nDigite a temperatura em K: ");
                    double k = scanner.nextDouble();

                    double c = k - 273.15;
                    double f = (c * 9/5) + 32;

                    System.out.println("Celsius: " + c + " °C");
                    System.out.println("Fahrenheit: " + f + " °F");
                    break;
                }

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
