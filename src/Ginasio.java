import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


/**
 * Gere as operações do sistema de gestão de sócios, atividades e marcações.
 *
 * @author Fausto Henriques
 * @author Rodrigo Correia
 */
public class Ginasio {

    private ArrayList<Socio> socios;
    private ArrayList<Instrutor> instrutores;
    private ArrayList<Atividade> atividades;
    private ArrayList<Marcacao> marcacoes;
    private Scanner scan;
    private ReadWrite readWrite = new ReadWrite();

    /** Contador utilizado para atribuir IDs aos sócios. */
    int idCount = 0;

    int sICount = 0;
    int sECount = 0;

    int aGCount = 0;
    int sPTCount = 0;



    /**
     * Construtor da classe. Carrega os dados dos ficheiros.
     *
     * @param scan scanner para leitura de entrada do utilizador
     */
    public Ginasio(Scanner scan) {
        this.scan = scan;
        socios = new ArrayList<>();
        instrutores = new ArrayList<>();
        atividades = new ArrayList<>();
        marcacoes = new ArrayList<>();

        int[] idCount = {0};
        int[] sICount = {0};
        int[] sECount = {0};
        int[] aGCount = {0};
        int[] sPTCount = {0};

        readWrite.ler(socios, instrutores, atividades, marcacoes, idCount, sICount, sECount, aGCount, sPTCount);

        this.idCount = idCount[0];
        this.sICount = sICount[0];
        this.sECount = sECount[0];
        this.aGCount = aGCount[0];
        this.sPTCount = sPTCount[0];
    }

    // Lógica



    /**
     * Lê um texto e verifica se está preenchido e se corresponde ao formato indicado.
     *
     * @param mensagem mensagem apresentada ao utilizador
     * @param regex formato que o texto deve cumprir, ou null
     * @return texto introduzido pelo utilizador
     */
    private String lerTexto(String mensagem, String regex) {
        while (true) {
            System.out.println(mensagem);

            String texto = scan.nextLine().trim();

            if (!texto.isEmpty()) {
                if (regex == null) {
                    return texto;
                }

                if (texto.matches(regex)) {
                    return texto;
                } else {
                    System.out.println("O texto não está no formato correto. Tente novamente.");
                }
            } else {
                System.out.println("O texto não pode estar vazio. Tente novamente.");
            }
        }
    }

    
    /**
     * Lê uma data e hora e verifica se os valores são válidos.
     *
     * @return data e hora introduzidas
     */
    private Tempo lerData() {
        while (true) {
            System.out.println("Insira a data (YYYY-MM-DD HH:mm):");

            String raw = scan.nextLine().trim();

            if (!raw.matches("[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}")) {
                System.out.println("Formato inválido. Exemplo: 2026-10-19 14:30. Tente novamente.");
                continue;
            }

            String[] dados = raw.split(" ");

            String[] data = dados[0].split("-");
            String[] horas = dados[1].split(":");

            try {
                int ano = Integer.parseInt(data[0]);
                int mes = Integer.parseInt(data[1]);
                int dia = Integer.parseInt(data[2]);
                int hora = Integer.parseInt(horas[0]);
                int minuto = Integer.parseInt(horas[1]);

                // Valida a data e a hora.
                LocalDateTime.of(ano, mes, dia, hora, minuto);

                return new Tempo(ano, mes, dia, hora, minuto);

            } catch (NumberFormatException | DateTimeException e) {
                System.out.println("Data ou hora inválida. Tente novamente.");
            }
        }
    }

    /**
     * Permite escolher um instrutor da lista disponível.
     *
     * @return instrutor escolhido, ou null se não existirem instrutores
     */
    private Instrutor selecionarInstrutor() {

        if (instrutores.isEmpty()) {
            System.err.println("Não existem instrutores registados.");
            return null;
        }

        while (true) {
            System.out.println("Lista de Instrutores:");

            for (int i = 0; i < instrutores.size(); i++) {
                System.out.println(i + " - " + instrutores.get(i).getNome());
            }

            int escolha = InputUtils.lerInteiro(scan, "Escolha um Instrutor:", 0);

            if (escolha < instrutores.size()) {
                return instrutores.get(escolha);
            }

            System.out.println("Escolha um instrutor válido.");
        }
    }

    /**
     * Permite escolher um sócio individual da lista disponível.
     *
     * @return sócio escolhido, ou null se a lista estiver vazia
     */
    private Socio selecionarSocio() {

        if (socios.isEmpty()) {
            System.err.println("Não existem socios registados.");
            return null;
        }

        while (true) {
            System.out.println("Lista de Sócios:");

            for (int i = 0; i < socios.size(); i++) {
                System.out.println(i + " - " + socios.get(i).getNome());
            }

            int escolha = InputUtils.lerInteiro(scan, "Escolha um Sócio:", 0);

            if (escolha < socios.size()) {
                return socios.get(escolha);
            }

            System.out.println("Escolha um sócio válido.");
        }
    }


    /**
     * Apresenta as modalidades disponíveis e permite escolher uma.
     *
     * @return modalidade escolhida
     */
    private ModalidadeEnum selecionarModalidade() {
        while (true) {
            System.out.println("Lista de Modalidades:");

            ModalidadeEnum values[] = ModalidadeEnum.values();

            for (int i = 0; i < values.length; i++) {
                System.out.println(i + " - " + values[i]);
            }

            int choice = InputUtils.lerInteiro(scan, "Escolha uma modalidade:", 0);

            if (choice >= 0 && choice < values.length) {
                return values[choice];
            }
            System.out.println("Escolha inválida. Selecione um dos índices apresentados.");
        }
    }

    /**
     * Apresenta os níveis disponíveis e permite escolher um.
     *
     * @return nível escolhido
     */
    private NivelEnum selecionarNivel() {
        while (true) {
            System.out.println("Lista de Niveis:");

            NivelEnum values[] = NivelEnum.values();

            for (int i = 0; i < values.length; i++) {
                System.out.println(i + " - " + values[i]);
            }

            int choice = InputUtils.lerInteiro(scan, "Escolha um Nivel: ", 0);

            if (choice >= 0 && choice < values.length) {
                return values[choice];
            }
            System.out.println("Escolha inválida. Selecione um dos índices apresentados.");
        }
    }

    /**
     * Permite escolher uma aula de grupo da lista disponível.
     *
     * @return aula escolhida, ou null se a lista estiver vazia
     */
    private Atividade selecionarAtividade() {

        if (atividades.isEmpty()) {
            System.err.println("Não existem aulas de grupo registadas.");
            return null;
        }

        while (true) {
            System.out.println("Lista de Atividades:");

            for (int i = 0; i < atividades.size(); i++) {
                System.out.println(i + " - " + atividades.get(i).getNome());
            }

            int escolha = InputUtils.lerInteiro(scan, "Escolha uma atividade:", 0);

            if (escolha < atividades.size()) {
                Atividade escolhida = atividades.get(escolha);
                if (!escolhida.isFull(marcacoes)) {
                    return escolhida;
                } else {
                    System.err.println("Atividade cheia, escolha outra");
                    // continua o loop para escolher outra
                }
            } else {
                System.err.println("Escolha uma atividade válida.");
            }
        }
    }



    /**
     * Verifica se existe sobreposição de horários na lista de atividades dadas.
     *
     * @param atividadesExistentes lista de atividades a verificar
     * @param tempo data e hora da nova atividade
     * @param duracao duração da nova atividade em minutos
     * @return true se não existir sobreposição, false caso contrário
     */
    private boolean verificarSobreposicao(List<Atividade> atividadesExistentes, Tempo tempo, int duracao) {
        for (Atividade a : atividadesExistentes) {
            Tempo dataExistente = a.getDate();

            if (dataExistente.getSimpleDate().equals(tempo.getSimpleDate())) {
                int inicioExistente = dataExistente.getMinutes();
                int fimExistente = inicioExistente + a.getDuracao();

                int inicioNovo = tempo.getMinutes();
                int fimNovo = inicioNovo + duracao;

                if (inicioNovo < fimExistente && fimNovo > inicioExistente) {
                    System.err.println("\nSobreposição de atividades.\n");
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Verifica se o sócio já tem uma marcação que coincide com o horário da atividade escolhida.
     */
    private boolean verificarSobrePosicoes(Socio socio, Tempo tempo, int duracao) {
        List<Atividade> atividadesDoSocio = new ArrayList<>();
        for (Marcacao m : marcacoes) {
            if (m.getSocio().getId() == socio.getId()) {
                atividadesDoSocio.add(m.getAtividade());
            }
        }
        return verificarSobreposicao(atividadesDoSocio, tempo, duracao);
    }

    /**
     * Verifica se o instrutor já tem uma atividade que coincide com o horário da atividade escolhida.
     */
    private boolean verificarSobrePosicoesInstrutor(Instrutor instrutor, Tempo tempo, int duracao) {
        List<Atividade> atividadesDoInstrutor = new ArrayList<>();
        for (Atividade a : atividades) {
            if (a.getInstrutor().getNome().equals(instrutor.getNome())) {
                atividadesDoInstrutor.add(a);
            }
        }
        return verificarSobreposicao(atividadesDoInstrutor, tempo, duracao);
    }


    // Registos

    /**
     * Recolhe os dados necessários e regista um sócio individual.
     *
     * @return true se o registo foi efetuado com sucesso
     */
    public boolean registarSocioIndividual() {
        // Recolher dados
        String nome = lerTexto("Insira o nome: ", null);

        int id = idCount;
        idCount += 1;

        String email = lerTexto(
                "Insira o email (ex: nome@gmail.com): ",
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

        int anoNascimento;
        do {
            anoNascimento = InputUtils.lerInteiro(scan, "Insira o ano de nascimento: ", 1900);
            if (anoNascimento > Year.now().getValue()) {
                System.out.println("O ano de nascimento não pode ser futuro.");
            }
        } while (anoNascimento > Year.now().getValue());

        // Registar sócio individual
        socios.add(new SocioIndividual(nome, id, email, anoNascimento));
        sICount++;

        readWrite.escrever(socios, instrutores, atividades, marcacoes);


        return true;
    }

    /**
     * Recolhe os dados necessários e regista um sócio empresa.
     *
     * @return true se o registo foi efetuado com sucesso
     */
    public boolean registarSocioEmpresa() {
        // Recolher dados
        String nome = lerTexto("Insira o nome: ", null);

        int id = idCount;
        idCount += 1;

        String nif = lerTexto("Insira o NIF: ", "[0-9]{9}");

        String email = lerTexto(
                "Insira o email (ex: nome@gmail.com): ",
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

        // Registar sócio empresa
        socios.add(new SocioEmpresa(nome, id, email, nif));
        sECount++;

        readWrite.escrever(socios, instrutores, atividades, marcacoes);

        return true;
    }

    /**
     * Recolhe os dados necessários e regista um instrutor.
     *
     * @return true se o registo foi efetuado com sucesso
     */
    public boolean registarInstrutor() {
        // Receber dados
        String nome = lerTexto("Insira o Nome:", null);

        String genero = lerTexto("Insira o Género", null);

        String formacao = lerTexto("Insira a Formação:", null);

        // Criar objeto instrutor
        instrutores.add(new Instrutor(nome, genero, formacao));

        readWrite.escrever(socios, instrutores, atividades, marcacoes);

        return true;
    }

    /**
     * Recolhe os dados e regista uma nova aula de grupo.
     *
     * @return true se registada com sucesso, false caso contrário (ex: instrutor indisponível)
     */
    public boolean registarAulaDeGrupo() {

        String nome = lerTexto("Insira o nome da Aula:", null);

        Tempo data = lerData();

        int duracao = InputUtils.lerInteiro(scan, "Insira a duração (minutos):", 1);

        Instrutor instrutor = selecionarInstrutor();

        if (instrutor == null) {
            return false;
        }

        if (!verificarSobrePosicoesInstrutor(instrutor, data, duracao)) {
            System.err.println("Escolha outro instrutor.");
            return false;
        }

        ModalidadeEnum modalidade = selecionarModalidade();

        int maxCap = InputUtils.lerInteiro(scan, "Insira a capacidade máxima: ", 1);

        atividades.add(new AulaGrupo(
                nome, instrutor, data, duracao, modalidade, maxCap));
        aGCount++;

        readWrite.escrever(socios, instrutores, atividades, marcacoes);

        return true;
    }

    /**
     * Recolhe os dados e regista uma sessão de Personal Training.
     *
     * @return true se registada com sucesso, false caso contrário (ex: instrutor indisponível)
     */
    public boolean registarSessaoPersonal() {

        String nome = lerTexto("Insira o nome da Sessão:", null);

        Tempo data = lerData();

        int duracao = InputUtils.lerInteiro(scan, "Insira a duração (minutos):", 1);

        Instrutor instrutor = selecionarInstrutor();

        if (instrutor == null) {
            return false;
        }

        if (!verificarSobrePosicoesInstrutor(instrutor, data, duracao)) {
            System.err.println("Escolha outro instrutor.");
            return false;
        }

        NivelEnum nivel = selecionarNivel();

        atividades.add(new SessaoPersonalTrainer(
                nome, instrutor, data, duracao, nivel));
        sPTCount++;

        readWrite.escrever(socios, instrutores, atividades, marcacoes);


        return true;
    }

    /**
     * Mostra os sócios individuais e os sócios empresa registados.
     */
    public void listarSocios() {

        if (socios.isEmpty()) {
            System.err.println("Não existem sócios registados");
            return;
        }

        for (Socio s : socios) {
            s.showData();
        }
    }

    /**
     * Mostra as aulas de grupo e as sessões de Personal Training registadas.
     */
    public void listarAtividades() {

        if (atividades.isEmpty()) {
            System.err.println("Não Existe Atividades Registadas");
            return;
        }

        System.out.println("\nAulas de Grupo\n");
        boolean temAG = false;
        for (Atividade a : atividades) {
            if (a.getCategoria().equals("AG")) {
                a.showData();
                temAG = true;
            }
        }
        if (!temAG) {
            System.out.println("(nenhuma)\n");
        }

        System.out.println("\nSessões de Personal Training\n");
        boolean temSPT = false;
        for (Atividade a : atividades) {
            if (a.getCategoria().equals("SPT")) {
                a.showData();
                temSPT = true;
            }
        }
        if (!temSPT) {
            System.out.println("(nenhuma)\n");
        }


    }

    /**
     * Cria uma marcação depois de selecionar um sócio e uma atividade.
     * Antes de a criar, verifica se existe sobreposição de horários.
     *
     * @return true se marcação criada com sucesso, false se erro durante a marcação
     */
    public boolean criarMarcacao() {

        // Selecionar sócio
        System.out.println("Escolha um sócio");

        Socio socio = selecionarSocio();

        // Verificar se foi selecionado um sócio
        if (socio == null) {
            System.err.println("Erro: nenhum sócio selecionado.");
            return false;
        }

        // Selecionar atividade e verificar sobreposições
        Atividade atividade;

        while (true) {
            System.out.println("Escolha uma atividade");

            atividade = selecionarAtividade();

            if (atividade == null) {
                return false;
            }

            boolean semSobreposicao = verificarSobrePosicoes(socio, atividade.getDate(), atividade.getDuracao());

            if (semSobreposicao) {
                break;
            }

            System.err.println("Escolha outra atividade ou horário.");
        }

        marcacoes.add(new Marcacao(socio, atividade));

        readWrite.escrever(socios, instrutores, atividades, marcacoes);

        return true;
    }

    /**
     * Mostra todas as marcações ordenadas por custo final (decrescente).
     */
    public void listarMarcacoesOrdenadas() {
        if (marcacoes.isEmpty()) {
            System.err.println("Não Existe Marcações");
            return;
        }

        double totalFaturado = 0.0;
        ArrayList<Marcacao> sorted = new ArrayList<>();

        for (Marcacao m : marcacoes) {
            if (m != null) {
                sorted.add(m);
            }
        }

        //Recomendado por IA
        sorted.sort(Comparator.comparingDouble(Marcacao::getCustoFinal).reversed());

        for (Marcacao m : sorted) {
            System.out.print(m);
            totalFaturado += m.getCustoFinal();
        }
        System.out.printf("Total faturado: %.2f €%n%n", totalFaturado);
    }

    /**
     * Apresenta um resumo do número de sócios e atividades registados.
     */
    public void resumirAtivadade() {
        System.out.println("Sócios Individual: " + sICount);
        System.out.println("Sócios Empresa: " + sECount);
        System.out.println("Aulas de Grupo: " + aGCount);
        System.out.println("Sessões de Personal Training: " + sPTCount + '\n');
    }

    // Falar com o professor sobre isto(Comparação de Atividades com Atividades da Marcação)


    /**
     * Identifica e apresenta a atividade com mais marcações.
     */
    public void listarAtividadePopular() {
        if (atividades.isEmpty()) {
            System.err.println("\nNão existem atividades registadas.\n");
            return;
        }

        if(marcacoes.isEmpty()){
            System.err.println("\nNão existem marcações registadas.\n");
            return;
        }

        Atividade maisPopular = atividades.get(0);
        int maximo = 0;

        for (Atividade atividade : atividades) {
            int contagem = 0;

            for (Marcacao outra : marcacoes) {
                if (outra == null) {
                    continue;
                }

                if (outra.getAtividade().getNome().equals(atividade.getNome())) {
                    contagem++;
                }
            }

            if (contagem > maximo) {
                maximo = contagem;
                maisPopular = atividade;
            }
        }

        if (maisPopular != null) {
            System.out.println(
                    "\n\nAtividade mais popular: " + maisPopular.getNome());
            System.out.println("Número de marcações: " + maximo + "\n\n");
        }
    }

    /**
     * Mostra o total gasto e poupado por um sócio, pedindo o ID ao utilizador.
     */
    public void mostrarValoresSocio() {
        if (socios.isEmpty()) {
            System.err.println("\nNão existem sócios registados.\n");
            return;
        }

        int id = InputUtils.lerInteiro(scan, "Insira o ID: ", 0);

        for (Socio s : socios) {
            if (s.getId() == id) {
                s.showValores(marcacoes);
                return;
            }
        }

        System.out.println("Não foram encontradas marcações para sócio com id " + id);
    }

    /**
     * Mostra a faturação total separada por tipo de atividade (aulas de grupo e personal training).
     */
    public void mostrarFaturacao() {
        double aulaGrupo = 0;
        double personalTraining = 0;

        for (Marcacao m : marcacoes) {
            if (m.getAtividade().getCategoria().equals("AG")) {
                aulaGrupo += m.getCustoFinal();
            } else if (m.getAtividade().getCategoria().equals("SPT")) {
                personalTraining += m.getCustoFinal();
            }
        }

        System.out.printf("\n\nSessões de Personal Training: %.2f €%n", personalTraining);
        System.out.printf("Aulas de Grupo: %.2f €%n", aulaGrupo);
        System.out.printf("Custo Final: %.2f €%n\n\n", aulaGrupo + personalTraining);
    }

    /**
     * Identifica e mostra o sócio que mais poupou com descontos nas suas marcações.
     */
    public void mostarMaisPoupado() {
        double maior = 0;
        Socio socio = null;
        for (Socio s : socios) {
            double v = s.getValorPoupado(marcacoes);
            if (v > maior) {
                maior = v;
                socio = s;
            }
        }

        System.out.printf("\n\nSócio que mais poupou foi: %s e poupou %.2f €%n\n\n", socio.getNome(), maior);
    }


    /**
     * Encerra o scanner e guarda dados.
     */
    public void close() {
        readWrite.escrever(socios, instrutores, atividades, marcacoes);
        scan.close();
    }
}