package br.ufjf.projetopoo.sistema;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

//LER O ARQUIVO .CSV
import java.io.BufferedReader;
import java.io.FileReader;
//import java.io.IOException;
import java.time.LocalDateTime;

//MODELOS
import br.ufjf.projetopoo.modelos.Passageiro;
import br.ufjf.projetopoo.modelos.Motorista;
import br.ufjf.projetopoo.modelos.Carona;
import br.ufjf.projetopoo.modelos.Endereco;
import br.ufjf.projetopoo.modelos.Veiculo;

public class Utilitarios {
    private static final Scanner leitor = new Scanner(System.in);
    
    // =================== LEITORES DE ENTRADA: GARANTIR QUE O USUÁRIO DIGITE O TIPO CORRETO ========
    // ===== LEITOR DE INTEIROS: EVITAR DE ALGUM ARROMBADO BOTAR TEXTO ONDE EH INTEIRO ======
    public static int lerInt(String msg) {
    while (true) {
        System.out.print(msg);
        String entrada = leitor.nextLine();

        // "^\\d+$" só aceita caracteres de 0 a 9 do início ao fim
        if (entrada.matches("^\\d+$")) {
            return Integer.parseInt(entrada);
        } else {
            System.out.println("Numero invalido. Digite apenas numeros positivos.");
        }
    }
}

    // ===== LEITOR DE STRINGS: GARANTIR QUE O USUÁRIO DIGITE APENAS LETRAS NO NOME ======
    public static String lerString(String msg) {
        while (true) {
            System.out.print(msg);
            String entrada = leitor.nextLine().trim(); // .trim() remove espaços inúteis no início/fim

            // Regex para aceitar apenas letras (incluindo acentos) e espaços
            if (entrada.matches("^[A-Za-zÀ-ÖØ-öø-ÿ\\s]+$")) {
                return entrada;
            } else {
                System.out.println("Entrada invalida. Digite apenas letras.");
            }
        }
    }
    // ==========================================================================================
    // ==========================================================================================
    
    
    // ================================= FINDERS =================================================
    public static Motorista encontraMotoristaCpf(List<Motorista> motoristas, String cpf){
        Motorista alvo;
        for(Motorista m : motoristas){
            if(m.getCpf().equals(cpf)){
                alvo = m;
                return alvo;
            }
        }
        return null;
    }
    
    public static Passageiro encontraPassageiroCpf(List<Passageiro> passageiros, String cpf){
        Passageiro alvo;
        for(Passageiro p : passageiros){
            if(p.getCpf().equals(cpf)){
                alvo = p;
                return alvo;
            }
        }
        return null;
    }
    // ========================================================================================
    
    
    
    // ============================= CARREGAR OS MOTORISTAS DO .CSV =================================
    public static void utilitarioCarregarMotoristasCSV(List<Motorista> motoristas) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("motoristas.csv"));
            String linha;

            br.readLine(); // pula cabeçalho

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");

                // ===== DADOS PESSOA =====
                String nome = dados[0];
                String cpf = dados[1];

                // ===== ENDERECO =====
                String tipo = dados[2];
                String nomeLog = dados[3];
                int numero = Integer.parseInt(dados[4]);
                String bairro = dados[5];
                String cidade = dados[6];
                String estado = dados[7];
                String pais = dados[8];
                String cep = dados[9];

                Endereco endereco = new Endereco(tipo, nomeLog, numero, bairro, cidade, estado, pais, cep);

                // ===== VEICULO =====
                String nomeV = dados[10];
                String modelo = dados[11];
                String placa = dados[12];
                String chassi = dados[13];
                int ano = Integer.parseInt(dados[14]);
                String cor = dados[15];

                Veiculo veiculo = new Veiculo(nomeV, modelo, placa, chassi, ano, cor);
                Motorista motorista = new Motorista(nome, cpf, endereco, veiculo);
                motoristas.add(motorista);
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ========================================================================================
    
    
    // ===================== CARREGAR OS PASSAGEIROS DO .CSV =================================
    public static void utilitarioCarregarPassageirosCSV(List<Passageiro> passageiros) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("passageiros.csv"));
            String linha;

            br.readLine(); // pula cabeçalho

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");

                // ===== DADOS PESSOA =====
                String nome = dados[0];
                String cpf = dados[1];

                // ===== ENDERECO =====
                String tipo = dados[2];
                String nomeLog = dados[3];
                int numero = Integer.parseInt(dados[4]);
                String bairro = dados[5];
                String cidade = dados[6];
                String estado = dados[7];
                String pais = dados[8];
                String cep = dados[9];

                Endereco endereco = new Endereco(tipo, nomeLog, numero, bairro, cidade, estado, pais, cep);

                Passageiro passageiro = new Passageiro(nome, cpf, endereco);
                passageiros.add(passageiro);
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // =========================================================================================


    
    // =================== VERIFACOES DE CONFLITO DE HORARIOS =================================
    public static boolean passageiroTemConflito(Passageiro passageiro, List<Carona> caronas , LocalDateTime novoInicio, LocalDateTime novoFim) {

        for (Carona c : caronas) {

            // verifica se eh o mesmo passageiro
            if (c.getPassageiro().getCpf().equals(passageiro.getCpf())) {

                // verifica conflito de horario
                if (novoInicio.isBefore(c.getFim()) && novoFim.isAfter(c.getInicio())) {
                    return true; //RETORNA TRUE CASO HAJA SOBREPOSICAO DE HORARIOS, AKA DEU MERDA.
                }
            }
        }
        return false;
    }
    
    public static boolean motoristaTemConflito(Motorista motorista, List<Carona> caronas, LocalDateTime novoInicio, LocalDateTime novoFim) {

        for (Carona c : caronas) {

            // verifica se eh o mesmo motorista
            if (c.getMotorista().getCpf().equals(motorista.getCpf())) {

                // verifica conflito de horario
                if (novoInicio.isBefore(c.getFim()) && novoFim.isAfter(c.getInicio())) {
                    return true;
                }
            }
        }
        return false;
    }
    //=========================================================================================



    // =================== SELECIONAR MOTORISTA ALEATORIO DISPONIVEL =================================
    public static Motorista selecionarMotoristaAleatorio(List<Motorista> motoristas,List<Carona> caronas,LocalDateTime inicio,LocalDateTime fim) {
        
    List<Motorista> disponiveis = new ArrayList<>();

    // filtra motoristas válidos
    for (Motorista m : motoristas) {
        if (m.taDisponivel()&& !motoristaTemConflito(m,caronas,inicio,fim)) {
            disponiveis.add(m);
        }
    }

    // nenhum disponível
    if (disponiveis.isEmpty()) {
        return null;
    }

    // sorteia motorista
    Random random = new Random();

    int indice = random.nextInt(disponiveis.size());

    return disponiveis.get(indice);
    // =========================================================================================
    }
}