import java.io.Serializable;
import java.util.ArrayList;

/**
 * Representa um sócio, com os respetivos dados pessoais e desconto.
 *
 * @author Fausto Henriques
 * @author Rodrigo Correia
 */
abstract class Socio implements Serializable {

    // Variáveis

    /** Nome do sócio. */
    private String nome;

    /** Identificador do sócio. */
    private int id;

    /** Endereço de correio eletrónico do sócio. */
    private String email;

    /** Desconto atribuído ao sócio. */
    private double desconto;

    /**
     * Cria um sócio com os dados indicados.
     *
     * @param nome nome do sócio
     * @param id identificador do sócio
     * @param email endereço de correio eletrónico do sócio
     * @param desconto desconto atribuído ao sócio
     */
    public Socio(String nome, int id, String email, double desconto) {
        this.nome = nome;
        this.id = id;
        this.email = email;
        this.desconto = desconto;
    }

    /**
     * Devolve o nome do sócio.
     *
     * @return nome do sócio
     */
    public String getNome() {
        return nome;
    }

    /**
     * Devolve o desconto atribuído ao sócio.
     *
     * @return desconto do sócio
     */
    public double getDesconto() {
        return desconto;
    }

    /**
     * Devolve o identificador único do sócio.
     *
     * @return identificador do sócio
     */
    public int getId() {
        return id;
    }

    /**
     * Devolve o endereço de correio eletrónico do sócio.
     *
     * @return endereço de correio eletrónico
     */
    public String getEmail() {
        return email;
    }

    abstract void showData();
    abstract String toWrite();

    /**
     * Mostra o total gasto e poupado pelo sócio nas suas marcações.
     *
     * @param marcacoes lista de marcações a analisar
     */
    public void showValores(ArrayList<Marcacao> marcacoes) {
        double valorTotal = 0;
        double valorPoupado = 0;

        for (Marcacao m : marcacoes) {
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

    /**
     * Devolve o valor total poupado pelo sócio nas suas marcações.
     *
     * @param marcacoes lista de marcações a analisar
     * @return valor total poupado
     */
    public double getValorPoupado(ArrayList<Marcacao> marcacoes) {
        double valorPoupado = 0;

        for (Marcacao m : marcacoes) {
            if (m != null && m.getSocio().getId() == getId()) {
                valorPoupado += m.getValorPoupado();
            }
        }

        return valorPoupado;
    }

}