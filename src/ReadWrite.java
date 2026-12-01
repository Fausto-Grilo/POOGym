import java.io.*;
import java.util.ArrayList;

public class ReadWrite {


    public ReadWrite(){

    }

    // Metodos Auxiliares

    private static Instrutor getInstrutorByName(ArrayList<Instrutor> instrutors, String name){
        for(Instrutor i: instrutors){
            if(i.getNome().equals(name)){
                return i;
            }
        }

        return null;
    }

    private static Tempo createDate(String fullDate){
        String[] parts = fullDate.strip().split("\\s+");
        if (parts.length != 2) return null;
        String[] date = parts[0].split("-");
        String[] time = parts[1].split(":");

        if(date.length != 3 || time.length != 2) return null;

        return new Tempo(Integer.parseInt(date[0]), Integer.parseInt(date[1]), Integer.parseInt(date[2]), Integer.parseInt(time[0]), Integer.parseInt(time[1]));
    }

    private static NivelEnum getNivelEnumByName(String name){
        NivelEnum[] values = NivelEnum.values();
        for(NivelEnum v: values){
            if(v.toString().equals(name)){
                return v;
            }
        }

        return null;
    }

    private static ModalidadeEnum getModalidadeEnumByName(String name){
        ModalidadeEnum[] values = ModalidadeEnum.values();
        for(ModalidadeEnum v: values){
            if(v.toString().equals(name)){
                return v;
            }
        }

        return null;
    }


    // Escrita

    public boolean escrever(ArrayList<Socio> socios, ArrayList<Instrutor> instrutores, ArrayList<Atividade> atividades, ArrayList<Marcacao> marcacoes){
        return(escreverSocios(socios) && escreverInstrutores(instrutores) && escreverAtividades(atividades) && escreverMarcacoes(marcacoes));
    }

    private static boolean escreverSocios(ArrayList<Socio> socios){
        File f = new File("socios.txt");
        try{
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Socio s: socios){
                bw.write(s.toWrite());
            }

            bw.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erro a escrever");
        }

        return false;
    }

    private static boolean escreverInstrutores(ArrayList<Instrutor> instrutores){
        File f = new File("instrutores.txt");
        try{
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Instrutor i: instrutores){
                bw.write(i.toWrite());
            }

            bw.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erro a escrever");
        }

        return false;
    }

    private static boolean escreverAtividades(ArrayList<Atividade> atividades){
        File f = new File("atividades.txt");
        try{
            FileWriter fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Atividade a: atividades){
                bw.write(a.toWrite());
            }

            bw.close();
            return true;
        } catch (IOException e) {
            System.err.println("Erro a escrever");
        }

        return false;
    }

    private static boolean escreverMarcacoes(ArrayList<Marcacao> marcacaos){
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

    public boolean ler(ArrayList<Socio> socios, ArrayList<Instrutor> instrutores, ArrayList<Atividade> atividades, ArrayList<Marcacao> marcacoes, int[] idCount, int[] sICount, int[] sECount, int[] aGCount, int[] sPTCount){
        return(lerSocios(socios, idCount, sICount, sECount) && lerInstrutores(instrutores) && lerAtividades(atividades, instrutores, aGCount, sPTCount) && lerMarcacoes(marcacoes));
    }

    private static boolean lerSocios(ArrayList<Socio> socios, int[] idCount, int[] sICount, int[] sECount){
        File f = new File("socios.txt");
        if (!f.exists()) {
            return true; // Ficheiro não existe
        }
        try{
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while((line = br.readLine()) != null){
                String[] params = line.strip().split("\\s*\\|\\s*");
                if(params.length != 5) return false;
                else{
                    // Verifica o Identificador
                    if(params[0].equals("SI")){
                        socios.add(new SocioIndividual(params[1], Integer.parseInt(params[2]), params[3], Integer.parseInt(params[4])));
                        sICount[0]++;
                        idCount[0]++;
                    } else if (params[0].equals("SE")) {
                        socios.add(new SocioEmpresa(params[1], Integer.parseInt(params[2]), params[3], params[4]));
                        sECount[0]++;
                        idCount[0]++;
                    }
                }
            }

            br.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static boolean lerInstrutores(ArrayList<Instrutor> instrutors){
        File f = new File("instrutores.txt");
        if (!f.exists()) {
            return true;
        }
        try{
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while((line = br.readLine()) != null){
                String[] params = line.strip().split("\\s*\\|\\s*");
                // Verifica o Identificador
                if(params[0].equals("I")){
                    if(params.length != 4) return false;
                    instrutors.add(new Instrutor(params[1], params[2], params[3]));
                }
            }

            br.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static boolean lerAtividades(ArrayList<Atividade> atividades, ArrayList<Instrutor> instrutors, int aGCount[], int sPTCount[]){
        File f = new File("atividades.txt");
        if (!f.exists()) {
            return true;
        }
        try{
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while((line = br.readLine()) != null){
                String[] params = line.strip().split("\\s*\\|\\s*");
                // Verifica o Identificador
                if(params[0].equals("AG")){
                    if(params.length != 7) return false;
                    Instrutor instrutor = getInstrutorByName(instrutors, params[2]);
                    if (instrutor == null) {
                        System.err.println("Instrutor não encontrado: " + params[2] + " - a ignorar aula");
                        continue;
                    }
                    atividades.add(new AulaGrupo(params[1], instrutor, createDate(params[3]), Integer.parseInt(params[4]), getModalidadeEnumByName(params[5]), Integer.parseInt(params[6])));
                    aGCount[0]++;
                } else if (params[0].equals("SPT")) {
                    if(params.length != 6) return false;
                    Instrutor instrutor = getInstrutorByName(instrutors, params[2]);
                    if (instrutor == null) {
                        System.err.println("Instrutor não encontrado: " + params[2] + " - a ignorar sessão");
                        continue;
                    }
                    atividades.add(new SessaoPersonalTrainer(params[1], instrutor, createDate(params[3]), Integer.parseInt(params[4]), getNivelEnumByName(params[5])));
                    sPTCount[0]++;
                }
            }

            br.close();
            return true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static boolean lerMarcacoes(ArrayList<Marcacao> marcacaos){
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
