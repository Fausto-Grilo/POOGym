import java.util.Scanner;

/**
 * Utilitários de entrada de dados partilhados.
 */
public final class InputUtils {

    private InputUtils() {}

    /**
     * Lê um número inteiro e verifica se respeita o valor mínimo.
     *
     * @param scan scanner a utilizar
     * @param mensagem mensagem apresentada ao utilizador
     * @param minimo valor mínimo permitido
     * @return número inteiro introduzido
     */
    public static int lerInteiro(Scanner scan, String mensagem, int minimo) {
        while (true) {
            System.out.println(mensagem);

            String entrada = scan.nextLine().trim();

            try {
                int valor = Integer.parseInt(entrada);

                if (valor >= minimo) {
                    return valor;
                }

                System.out.println("O valor mínimo permitido é " + minimo + ". Tente novamente.");

            } catch (NumberFormatException e) {
                System.out.println("Insira um número inteiro válido. Tente novamente.");
            }
        }
    }
}