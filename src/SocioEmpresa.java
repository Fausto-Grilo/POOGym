import java.util.ArrayList;

/**
 * Representa um sócio de uma empresa.
 * Herda os dados pessoais e o desconto da classe {@link Socio}.
 * @author Fausto Henriques
 * @author Rodrigo Correia
 */
public class SocioEmpresa extends Socio {

    // Variáveis

    /** Número de identificação fiscal da empresa. */
    private String nif;

    // Construtor

    /**
     * Cria um sócio de empresa com os dados indicados.
     *
     * @param nome nome da empresa
     * @param id identificador do sócio
     * @param email endereço de correio eletrónico
     * @param nif número de identificação fiscal da empresa
     */
    public SocioEmpresa(String nome, int id, String email, String nif) {
        super(nome, id, email, 0.2);
        this.nif = nif;
    }

    /**
     * Apresenta os dados do sócio de empresa na consola.
     */
    public void showData() {
        System.out.println("Nome da Empresa: " + getNome());
        System.out.println("NIF: " + nif);
        System.out.println("ID: " + getId());
        System.out.println("Email: " + getEmail());
        System.out.println("Desconto: " + getDesconto() * 100 + "%\n");
    }

    public String toWrite(){
        return "SE | " + getNome() + " | " + getId() + " | " + getEmail() + " | " + nif + "\n";
    }

    public void showValores(ArrayList<Marcacao> marcacoes) {
        double valorTotal = 0;
        double valorPoupado = 0;

        for (int i = 0; i < marcacoes.size(); i++) {
            Marcacao m = marcacoes.get(i);

            if (m != null && m.getSocio().getId() == getId()) {
                valorTotal += m.getCustoFinal();
                valorPoupado += m.getValorPoupado();
            }
        }

        if (valorTotal > 0 || valorPoupado > 0) {
            System.out.printf("%nValor gasto: %.2f €%nValor poupado: %.2f €%n%n",
                    valorTotal, valorPoupado);
        } else {
            System.err.println("\nID inválido ou sem marcações\n");
        }
    }
}