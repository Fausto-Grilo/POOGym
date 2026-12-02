import java.io.*;
import java.util.ArrayList;

/**
 * Responsável por ler e gravar os dados do sistema em ficheiros.
 * Guarda sócios, instrutores, atividades em ficheiros de texto e as marcações
 * num ficheiro binário serializado.
 */
public class ReadWrite {


    public ReadWrite() {
    }

    // Métodos auxiliares

    /**
     * Procura um instrutor pelo nome na lista.
     *
     * @param instrutors lista de instrutores
     * @param name nome a procurar
     * @return instrutor encontrado ou null se não existir
     */
    private static Instrutor getInstrutorByName(ArrayList<Instrutor> instrutors, String name) {
        for (Instrutor i : instrutors) {
            if (i.getNome().equals(name)) {
                return i;
            }
        }
        return null;
    }

    /**
     * Converte uma string de data/hora num objeto Tempo.
     *
     * @param fullDate string no formato "YYYY-MM-DD HH:mm"
     * @return objeto Tempo ou null se o formato for inválido
     */
    private static Tempo createDate(String fullDate) {
        String[] parts = fullDate.strip().split("\\s+");
        if (parts.length != 2) return null;
        String[] date = parts[0].split("-");
        String[] time = parts[1].split(":");

        if (date.length != 3 || time.length != 2) return null;

        return new Tempo(Integer.parseInt(date[0]), Integer.parseInt(date[1]), Integer.parseInt(date[2]),
                Integer.parseInt(time[0]), Integer.parseInt(time[1]));
    }

    /**
     * Procura um nível pelo nome no enum.
     *
     * @param name nome do nível
     * @return nível correspondente ou null se não existir
     */
    private static NivelEnum getNivelEnumByName(String name) {
        for (NivelEnum v : NivelEnum.values()) {
            if (v.toString().equals(name)) {
                return v;
            }
        }
        return null;
    }

    /**
     * Procura uma modalidade pelo nome no enum.
     *
     * @param name nome da modalidade
     * @return modalidade correspondente ou null se não existir
     */
    private static ModalidadeEnum getModalidadeEnumByName(String name) {
        for (ModalidadeEnum v : ModalidadeEnum.values()) {
            if (v.toString().equals(name)) {
                return v;
            }
        }
        return null;
    }


    // Escrita

    /**
     * Grava todos os dados do sistema nos respetivos ficheiros.
     *
     * @param socios lista de sócios
     * @param instrutores lista de instrutores
     * @param atividades lista de atividades
     * @param marcacoes lista de marcações
     * @return true se tudo foi gravado com sucesso
     */
    public boolean escrever(ArrayList<Socio> socios, ArrayList<Instrutor> instrutores,
                            ArrayList<Atividade> atividades, ArrayList<Marcacao> marcacoes) {
        return (escreverSocios(socios) && escreverInstrutores(instrutores)
                && escreverAtividades(atividades) && escreverMarcacoes(marcacoes));
    }

    /**
     * Grava a lista de sócios no ficheiro socios.txt.
     *
     * @param socios lista de sócios a gravar
     * @return true se gravado com sucesso
     */
    private static boolean escreverSocios(ArrayList<Socio> socios) {
        File f = new File("socios.txt");
        try {
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Socio s : socios) {
                bw.write(s.toWrite());
            }

            bw.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erro a escrever sócios");
        }
        return false;
    }

    /**
     * Grava a lista de instrutores no ficheiro instrutores.txt.
     *
     * @param instrutores lista de instrutores a gravar
     * @return true se gravado com sucesso
     */
    private static boolean escreverInstrutores(ArrayList<Instrutor> instrutores) {
        File f = new File("instrutores.txt");
        try {
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Instrutor i : instrutores) {
                bw.write(i.toWrite());
            }

            bw.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erro a escrever instrutores");
        }
        return false;
    }

    /**
     * Grava a lista de atividades no ficheiro atividades.txt.
     *
     * @param atividades lista de atividades a gravar
     * @return true se gravado com sucesso
     */
    private static boolean escreverAtividades(ArrayList<Atividade> atividades) {
        File f = new File("atividades.txt");
        try {
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Atividade a : atividades) {
                bw.write(a.toWrite());
            }

            bw.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erro a escrever atividades");
        }
        return false;
    }

    /**
     * Grava a lista de marcações no ficheiro binário marcacoes.obj.
     *
     * @param marcacaos lista de marcações a gravar
     * @return true se gravado com sucesso
     */
    private static boolean escreverMarcacoes(ArrayList<Marcacao> marcacaos) {
        File f = new File("marcacoes.obj");
        try {
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(marcacaos);
            oos.close();
            return true;
        } catch (FileNotFoundException ex) {
            System.err.println("Erro a criar ficheiro: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("Erro a escrever para o ficheiro: " + ex.getMessage());
        }
        return false;
    }

    // Leitura

    /**
     * Lê todos os dados dos ficheiros e preenche as listas.
     *
     * @param socios lista onde colocar os sócios lidos
     * @param instrutores lista onde colocar os instrutores lidos
     * @param atividades lista onde colocar as atividades lidas
     * @param marcacoes lista onde colocar as marcações lidas
     * @param idCount contador de IDs (array de 1 elemento para passar por referência)
     * @param sICount contador de sócios individuais
     * @param sECount contador de sócios empresa
     * @param aGCount contador de aulas de grupo
     * @param sPTCount contador de sessões personal trainer
     * @return true se tudo foi lido com sucesso
     */
    public boolean ler(ArrayList<Socio> socios, ArrayList<Instrutor> instrutores,
                       ArrayList<Atividade> atividades, ArrayList<Marcacao> marcacoes,
                       int[] idCount, int[] sICount, int[] sECount, int[] aGCount, int[] sPTCount) {
        return (lerSocios(socios, idCount, sICount, sECount)
                && lerInstrutores(instrutores)
                && lerAtividades(atividades, instrutores, aGCount, sPTCount)
                && lerMarcacoes(marcacoes));
    }

    /**
     * Lê os sócios do ficheiro socios.txt.
     *
     * @param socios lista onde colocar os sócios lidos
     * @param idCount contador de IDs
     * @param sICount contador de sócios individuais
     * @param sECount contador de sócios empresa
     * @return true se lido com sucesso ou ficheiro não existe
     */
    private static boolean lerSocios(ArrayList<Socio> socios, int[] idCount, int[] sICount, int[] sECount) {
        File f = new File("socios.txt");
        if (!f.exists()) {
            return true; // Ficheiro não existe
        }
        try {
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] params = line.strip().split("\\s*\\|\\s*");
                if (params.length != 5) return false;
                if (params[0].equals("SI")) {
                    socios.add(new SocioIndividual(params[1], Integer.parseInt(params[2]), params[3], Integer.parseInt(params[4])));
                    sICount[0]++;
                    idCount[0]++;
                } else if (params[0].equals("SE")) {
                    socios.add(new SocioEmpresa(params[1], Integer.parseInt(params[2]), params[3], params[4]));
                    sECount[0]++;
                    idCount[0]++;
                }
            }

            br.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Lê os instrutores do ficheiro instrutores.txt.
     *
     * @param instrutors lista onde colocar os instrutores lidos
     * @return true se lido com sucesso ou ficheiro não existe
     */
    private static boolean lerInstrutores(ArrayList<Instrutor> instrutors) {
        File f = new File("instrutores.txt");
        if (!f.exists()) {
            return true;
        }
        try {
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] params = line.strip().split("\\s*\\|\\s*");
                if (params[0].equals("I")) {
                    if (params.length != 4) return false;
                    instrutors.add(new Instrutor(params[1], params[2], params[3]));
                }
            }

            br.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Lê as atividades do ficheiro atividades.txt.
     *
     * @param atividades lista onde colocar as atividades lidas
     * @param instrutors lista de instrutores para associar às atividades
     * @param aGCount contador de aulas de grupo
     * @param sPTCount contador de sessões personal trainer
     * @return true se lido com sucesso ou ficheiro não existe
     */
    private static boolean lerAtividades(ArrayList<Atividade> atividades, ArrayList<Instrutor> instrutors,
                                         int aGCount[], int sPTCount[]) {
        File f = new File("atividades.txt");
        if (!f.exists()) {
            return true;
        }
        try {
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] params = line.strip().split("\\s*\\|\\s*");
                if (params[0].equals("AG")) {
                    if (params.length != 7) return false;
                    Instrutor instrutor = getInstrutorByName(instrutors, params[2]);
                    if (instrutor == null) {
                        System.err.println("Instrutor não encontrado: " + params[2] + " - a ignorar aula");
                        continue;
                    }
                    atividades.add(new AulaGrupo(params[1], instrutor, createDate(params[3]),
                            Integer.parseInt(params[4]), getModalidadeEnumByName(params[5]), Integer.parseInt(params[6])));
                    aGCount[0]++;
                } else if (params[0].equals("SPT")) {
                    if (params.length != 6) return false;
                    Instrutor instrutor = getInstrutorByName(instrutors, params[2]);
                    if (instrutor == null) {
                        System.err.println("Instrutor não encontrado: " + params[2] + " - a ignorar sessão");
                        continue;
                    }
                    atividades.add(new SessaoPersonalTrainer(params[1], instrutor, createDate(params[3]),
                            Integer.parseInt(params[4]), getNivelEnumByName(params[5])));
                    sPTCount[0]++;
                }
            }

            br.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Lê as marcações do ficheiro binário marcacoes.obj.
     *
     * @param marcacaos lista onde colocar as marcações lidas
     * @return true se lido com sucesso ou ficheiro não existe
     */
    private static boolean lerMarcacoes(ArrayList<Marcacao> marcacaos) {
        File f = new File("marcacoes.obj");
        if (!f.exists()) {
            return true;
        }
        try {
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            ArrayList<Marcacao> loaded = (ArrayList<Marcacao>) ois.readObject();
            marcacaos.clear();
            marcacaos.addAll(loaded);
            ois.close();
            return true;
        } catch (FileNotFoundException ex) {
            System.err.println("Erro a abrir ficheiro: " + ex.getMessage());
        } catch (IOException ex) {
            System.err.println("Erro a ler ficheiro: " + ex.getMessage());
        } catch (ClassNotFoundException ex) {
            System.err.println("Erro a converter objeto: " + ex.getMessage());
        }
        return false;
    }


}
