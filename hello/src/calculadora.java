import java.util.Scanner;
public class calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("=== Calculadora ===");

        while (continuar) {
            System.out.print("\nDigite o primeiro número: ");
            double num1 = lerNumero(scanner);
            System.out.println("Escolha a operação (+ - * /): ");
            String operacao = scanner.next();
            System.out.println("Digite o segundo número: ");
            double num2 = lerNumero(scanner);
            double resultado;
            boolean operacaoValida = true;

            switch (operacao) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Erro: Divisão por zero não é permitida.");
                        operacaoValida = false;
                        resultado = 0; // Valor padrão
                    }
                    break;
                default:
                    System.out.println("Operação inválida. Tente novamente.");
                    operacaoValida = false;
                    resultado = 0; // Valor padrão
            }

            if (operacaoValida) {
                System.out.println("Resultado: " + resultado);
            }
            System.out.print("Deseja realizar outra operação? (s/n): ");
            String resposta = scanner.next();
            continuar = resposta.equalsIgnoreCase("s");
        }
        scanner.close();
    }

    private static double lerNumero(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.next(); // Limpa a entrada inválida
        }
        return scanner.nextDouble();
    }
}