import java.util.Scanner;

public class QuestaoMultiplaEscolha {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        char resposta;
        int tentativa = 0;
        boolean acertou = false;

        do {

            tentativa++;

            // Enunciado
            System.out.println("\nQual estrutura é usada para repetição em Java?");
            System.out.println("(a) if");
            System.out.println("(b) switch");
            System.out.println("(c) for");
            System.out.println("(d) break");
            System.out.println("(e) case");
            System.out.print("Escolha uma alternativa: ");

            resposta = scanner.next().toLowerCase().charAt(0);

            // Switch para verificar resposta
            switch (resposta) {

                case 'c':
                    System.out.println("Resposta correta!");
                    System.out.println("Você acertou na tentativa " + tentativa);
                    acertou = true;
                    break;

                case 'a':
                case 'b':
                case 'd':
                case 'e':
                    System.out.println("Resposta incorreta.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (!acertou && tentativa < 3);

        // Caso erre as 3 tentativas
        if (!acertou) {
            System.out.println("\nResposta incorreta nas 3 tentativas.");
        }

        scanner.close();
    }
}