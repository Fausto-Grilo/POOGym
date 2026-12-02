import java.util.Scanner;

/**
 * Ponto de entrada da aplicação. Apresenta o menu principal e gere a interação
 * com o utilizador, delegando as operações ao {@link Ginasio}.
 *
 * @author Fausto Henriques
 * @author Rodrigo Correia
 */
public class Main {


    /**
     * Inicia o programa, prepara as listas e apresenta o menu principal.
     *
     * @param args argumentos da linha de comandos (não utilizados)
     */
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Ginasio gym = new Ginasio(scan);

        // Menu principal
        while (true) {
            System.out.println("1 - Registar um novo sócio individual");
            System.out.println("2 - Registar um novo sócio empresa");
            System.out.println("3 - Registar um novo instrutor");
            System.out.println("4 - Registar uma nova atividade");
            System.out.println("5 - Listar sócios");
            System.out.println("6 - Listar atividades");
            System.out.println("7 - Criar marcação");
            System.out.println("8 - Listar marcações");
            System.out.println("9 - Resumo de sócios e atividades");
            System.out.println("10 - Mostrar atividade mais popular");
            System.out.println("11 - Mostrar valores de um sócio");
            System.out.println("12 - Mostrar faturação");
            System.out.println("13 - Mostrar sócio que mais poupou");
            System.out.println("14 - Sair");

            int choice = InputUtils.lerInteiro(scan, "Escolha: ", 1);

            switch (choice) {
                case 1:
                    gym.registarSocioIndividual();
                    break;

                case 2:
                    gym.registarSocioEmpresa();
                    break;

                case 3:
                    gym.registarInstrutor();
                    break;

                case 4:
                    System.out.println("1 - Registar aula de grupo");
                    System.out.println("2 - Registar sessão personal trainer");

                    int c = InputUtils.lerInteiro(scan, "Escolha: ", 1);

                    switch (c) {
                        case 1:
                            gym.registarAulaDeGrupo();
                            break;

                        case 2:
                            gym.registarSessaoPersonal();
                            break;

                        default:
                            break;
                    }
                    break;

                case 5:
                    gym.listarSocios();
                    break;

                case 6:
                    gym.listarAtividades();
                    break;

                case 7:
                    gym.criarMarcacao();
                    break;

                case 8:
                    gym.listarMarcacoesOrdenadas();
                    break;

                case 9:
                    gym.resumirAtivadade();
                    break;

                case 10:
                    gym.listarAtividadePopular();
                    break;

                case 11:
                    gym.mostrarValoresSocio();
                    break;

                case 12:
                    gym.mostrarFaturacao();
                    break;

                case 13:
                    gym.mostarMaisPoupado();
                    break;

                case 14:
                    gym.close();
                    scan.close();
                    return;

                default:
                    System.out.println("Escolha Inválida");
            }
        }
    }

}

