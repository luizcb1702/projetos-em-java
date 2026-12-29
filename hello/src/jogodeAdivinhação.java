import java.util.Random;
import java.util.Scanner;
// Jogo de Adivinhação
public class jogodeAdivinhação {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner (System.in);
        int numeroAleatorio = random.nextInt(100) + 1;
        int tentativas = 0;
        boolean acertou = false;

        System.out.println("Bem-vindo ao jogo de adivinhação!");
        System.out.println("Tente adivinhar o número entre 1 e 100.");

        // Loop principal do jogo
        while (!acertou) {
            System.out.print("Digite seu palpite: ");
            int palpite = scanner.nextInt();
            tentativas++;

            if (palpite < numeroAleatorio) {
                System.out.println("Muito baixo! Tente novamente.");
            } else if (palpite > numeroAleatorio) {
                System.out.println("Muito alto! Tente novamente.");
            } else {
                acertou = true;
                System.out.println("Parabéns! Você acertou o número " + numeroAleatorio + " em " + tentativas + " tentativas.");
            }
        }

        scanner.close();
    }
}