package br.ufjf.projetopoo.sistema;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

//import java.io.IOException;
import java.time.LocalDateTime;

//MODELOS
import br.ufjf.projetopoo.modelos.Passageiro;
import br.ufjf.projetopoo.modelos.Motorista;
import br.ufjf.projetopoo.modelos.Carona;
import br.ufjf.projetopoo.modelos.Endereco;
import br.ufjf.projetopoo.modelos.Veiculo;
import br.ufjf.projetopoo.modelos.Pessoa;

public class Sistema {

    Scanner leitor = new Scanner(System.in);
    List<Motorista> motoristas = new ArrayList<>();
    List<Passageiro> passageiros = new ArrayList<>();
    List<Carona> caronas = new ArrayList<>();

    // CARREGA MOTORISTAS DO .CSV
    public void carregarMotoristasCSV() {
        Utilitarios.utilitarioCarregarMotoristasCSV(motoristas);
        System.out.println("Motoristas iniciais carregados!");
        System.out.println("");
    }

    // CARREGA PASSAGEIROS DO .CSV
    public void carregarPassageirosCSV() {
        Utilitarios.utilitarioCarregarPassageirosCSV(passageiros);
    }

    // ======================== METODOS PRINCIPAIS ==============================
    // ==========================================================================
    // ==========================================================================
    
    
    
    //          ************** METODOS MOTORISTA **************
    // 1) CADASTRO DE MOTORISTA
    public void cadastrarMotorista() {
        System.out.println("=== CADASTRO MOTORISTA ===");
        String nome = Utilitarios.lerString("Digite o nome: ");
        System.out.println("Digite o cpf: ");
        String cpf = leitor.nextLine();
        Endereco endereco = cadastrarEndereco();
        Veiculo veiculo = cadastrarVeiculo();
        if (veiculo == null) {
            System.out.println("Cadastro cancelado.");
            return;
        }

        Motorista motorista = new Motorista(nome, cpf, endereco, veiculo);
        motoristas.add(motorista);
        System.out.println("Motorista cadastrado com sucesso!");
    }

    
    
    // 2) EXIBIR MOTORISTAS CADASTRADOS
    public void exibirMotoristas() {
        if (motoristas.isEmpty()) {
            System.out.println("nenhum motorista cadastrado.");
            return;
        }

        System.out.println("=== MOTORISTAS ===");

        for (Motorista m : motoristas) {
            System.out.println("------------------");
            System.out.println("Nome Motorista: " + m.getNome());
            System.out.println("CPF Motorista: " + m.getCpf());

            if (m.getVeiculo() != null) {
                System.out.println("Veiculo: " + m.getVeiculo().getModeloVeiculo());
            }
        }
    }

    
    
    // 3) EXIBIR DADOS DE UM MOTORISTA
    public void exibirDadosMotorista() {
        atualizarStatusUsuarios();
        if (motoristas.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }

        System.out.println("Digite o CPF do motorista que deseja exibir: ");
        String cpf = leitor.nextLine();
        Motorista exibir = Utilitarios.encontraMotoristaCpf(motoristas, cpf); //MOTORISTA FINDER

        if (exibir != null) {
            System.out.println("----------------------");
            System.out.println("Nome: " + exibir.getNome());
            System.out.println("CPF: " + exibir.getCpf());
            System.out.println("Disponivel: " + (exibir.taDisponivel() ? "Sim" : "Nao"));

            // ===== ENDEREÇO =====
            Endereco e = exibir.getEndereco();
            if (e != null) {
                System.out.println("Endereco:");
                System.out.println(
                        "  " + e.getTipoLogradouro() + " " + e.getNomeLogradouro() + ", " + e.getNumeroMoradia());
                System.out.println("  Bairro: " + e.getBairro());
                System.out.println("  Cidade: " + e.getCidade() + " - " + e.getEstado());
                System.out.println("  País: " + e.getPais());
                System.out.println("  CEP: " + e.getCep());
            }

            // ===== VEÍCULO =====
            Veiculo v = exibir.getVeiculo();
            if (v != null) {
                System.out.println("Veiculo:");
                System.out.println("  Nome: " + v.getNomeVeiculo());
                System.out.println("  Modelo: " + v.getModeloVeiculo());
                System.out.println("  Placa: " + v.getPlacaVeiculo());
                System.out.println("  Chassi: " + v.getChassiVeiculo());
                System.out.println("  Ano: " + v.getAnoFabricacao());
                System.out.println("  Cor: " + v.getCorVeiculo());
            } else {
                System.out.println("Sem veículo");
            }
        } else {
            System.out.println("Motorista nao encontrado.");
            return;
        }
    }

    
    
    // 4) DELETAR MOTORISTA CADASTRADO
    public void deletarMotorista() {
        if (motoristas.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }

        System.out.println("Digite o CPF do motorista que deseja remover: ");
        String cpf = leitor.nextLine();
        Motorista removido = Utilitarios.encontraMotoristaCpf(motoristas, cpf); //MOTORISTA FINDER

        if (removido != null) {
            motoristas.remove(removido);
            System.out.println("Motorista deletado com sucesso!");
        } else {
            System.out.println("Motorista não encontrado.");
        }
    }

    
    
    // 5) EDITAR DADOS DE UM MOTORISTA
    public void editarDadosMotorista() {
        if (motoristas.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }

        System.out.println("Digite o CPF do motorista que deseja editar: ");
        String cpf = leitor.nextLine();
        Motorista editar = Utilitarios.encontraMotoristaCpf(motoristas, cpf); //MOTORISTA FINDER

        if (editar != null) {
            System.out.println("=== EDITAR O MOTORISTA " + editar.getNome() + " === ");
            int index = 99;
            while (index != 0) {
                System.out.println("Digite 1 para editar o endereco.");
                System.out.println("Digite 2 para editar o veiculo.");
                System.out.println("Digite 0 para sair.");
                index = Utilitarios.lerInt("Digite: ");

                if (index == 1) {
                    System.out.println("=== EDITANDO ENDERECO ===");
                    editarEnderecoPessoa(editar);
                    System.out.println("=== EDICAO DE ENDERECO FINALIZADA ===.");
                } else if (index == 2) {
                    System.out.println("=== EDITANDO VEICULO ===");
                    editarVeiculoMotorista(editar);
                    System.out.println("=== EDICAO DE VEICULO FINALIZADA ===");
                } else if (index != 1 && index != 2 && index != 0) {
                    System.out.println("Valor invalido, tente novamente.");
                    System.out.println("Digite 1 para editar o endereco.");
                    System.out.println("Digite 2 para editar o veiculo.");
                    System.out.println("Digite 0 para sair.");
                    index = Utilitarios.lerInt("Digite: ");
                }
            }
        } else {
            System.out.println("Motorista nao encontrado.");
            return;
        }
    }
//****************************FIM METODOS MOTORISTA****************************
//*****************************************************************************
    
    





//      ***********************METODOS PASSAGEIRO************************
    // 6) CADASTRO DE PASSAGEIRO
    public void cadastrarPassageiro() {
        System.out.println("=== CADASTRO PASSAGEIRO ===");
        String nome = Utilitarios.lerString("Digite o nome: ");
        System.out.println("Digite o cpf: ");
        String cpf = leitor.nextLine();
        Endereco endereco = cadastrarEndereco();
        Passageiro passageiro = new Passageiro(nome, cpf, endereco);
        passageiros.add(passageiro);
        System.out.println("Passageiro cadastrado com sucesso!");
    }

    
    
    // 7) EXIBIR PASSAGEIROS CADASTRADOS
    public void exibirPassageiros() {
        if (passageiros.isEmpty()) {
            System.out.println("nenhum passageiro cadastrado.");
            return;
        }

        System.out.println("=== PASSAGEIROS === ");

        for (Passageiro p : passageiros) {
            System.out.println("-----------------");
            System.out.println("Nome Passageiro: " + p.getNome());
            System.out.println("CPF Passageiro: " + p.getCpf());
        }
    }

    
    
    // 8) EXIBIR DADOS DE UM PASSAGEIRO
    public void exibirDadosPassageiro() {
        if (passageiros.isEmpty()) {
            System.out.println("Nenhum passageiro cadastrado.");
            return;
        }

        System.out.println("Digite o CPF do passageiro que deseja exibir: ");
        String cpf = leitor.nextLine();
        Passageiro exibir = Utilitarios.encontraPassageiroCpf(passageiros, cpf); //Passageiro FINDER

        if (exibir == null) {
            System.out.println("Passageiro nao encontrado.");
            return;
        } else {
            System.out.println("----------------------");
            System.out.println("Nome: " + exibir.getNome());
            System.out.println("CPF: " + exibir.getCpf());

            // PARTE DO ENDERECO
            Endereco e = exibir.getEndereco();
            if (e != null) {
                System.out.println("Endereco:");
                System.out.println(
                        "  " + e.getTipoLogradouro() + " " + e.getNomeLogradouro() + ", " + e.getNumeroMoradia());
                System.out.println("  Bairro: " + e.getBairro());
                System.out.println("  Cidade: " + e.getCidade() + " - " + e.getEstado());
                System.out.println("  País: " + e.getPais());
                System.out.println("  CEP: " + e.getCep());
            }
        }
    }
    
    
    
    // 9) DELETAR PASSAGEIRO CADASTRADO
    public void deletarPassageiro() {
        if (passageiros.isEmpty()) {
            System.out.println("Nenhum passageiro cadastrado.");
            return;
        }

        System.out.println("Digite o CPF do passageiro que deseja remover: ");
        String cpf = leitor.nextLine();
        Passageiro removido = Utilitarios.encontraPassageiroCpf(passageiros, cpf); //PASSAGEIRO FINDER

        if (removido != null) {
            passageiros.remove(removido);
            System.out.println("Passageiro deletado com sucesso!");
        } else {
            System.out.println("Passageiro não encontrado");
            return;
        }
    }
    
    
    
    // 10) EDITAR DADOS DE UM PASSAGEIRO
    public void editarDadosPassageiro() {
        if (passageiros.isEmpty()) {
            System.out.println("Nenhum passageiro cadastrado.");
            return;
        }

        System.out.println("Digite o CPF do passageiro que deseja editar: ");
        String cpf = leitor.nextLine();
        Passageiro editar = Utilitarios.encontraPassageiroCpf(passageiros, cpf); //PASSAGEIRO FINDER

        if (editar != null) {
            System.out.println("=== EDITAR O PASSAGEIRO " + editar.getNome() + " === ");
            int index = 99;
            while (index != 0) {
                System.out.println("Digite 1 para editar o endereco.");
                System.out.println("Digite 0 para sair.");
                index = Utilitarios.lerInt("Digite: ");

                if (index == 1) {
                    System.out.println("=== EDITANDO ENDERECO ===");
                    editarEnderecoPessoa(editar);
                    System.out.println("=== EDICAO DE ENDERECO FINALIZADA ===.");
                } else if (index != 1 && index != 0) {
                    System.out.println("Valor invalido, tente novamente.");
                    System.out.println("Digite 1 para editar o endereco.");
                    System.out.println("Digite 0 para sair.");
                    index = Utilitarios.lerInt("Digite: ");
                }
            }
        } else {
            System.out.println("Passageiro nao encontrado.");
            return;
        }
    }
    //****************************FIM METODOS PASSAGEIRO****************************
    //*****************************************************************************

    
    




    //              *****************METODOS CARONA******************
    // 11) CADASTRAR CARONA
    public void cadastrarCarona() {
        atualizarAgendamentoCaronas();
        System.out.println("=== CADASTRO DE CARONA ===");
        
        System.out.println("Digite o cpf do passageiro: ");
        String cpf = leitor.nextLine();
        Passageiro passageiroCarona = Utilitarios.encontraPassageiroCpf(passageiros, cpf);
        
        if(passageiroCarona == null){
            System.out.println("Passageiro não encontrado.");
            return;
        }
        
        if(passageiroCarona.taEmCarona()){
            System.out.println("Pasageiro jah estah em uma carona.");
            return;
        }
        
        // origem e destino
        System.out.println("=== ORIGEM ===");
        Endereco origem = cadastrarEndereco();
        System.out.println("=== DESTINO ===");
        Endereco destino = cadastrarEndereco();
        if(origem.getCep().equals(destino.getCep())){
            System.out.println("Origem e destino nao podem ser iguais.");
            return;
        }
        
        // DATA E HORA ATUAL DA CARONA
        LocalDateTime inicio = LocalDateTime.now();
        Random random = new Random();
        int duracao = random.nextInt(3) + 1;
        LocalDateTime fim = inicio.plusHours(duracao);
        
        // validar conflito passageiro
        if(Utilitarios.passageiroTemConflito(passageiroCarona, caronas, inicio, fim)){
            System.out.println("Passageiro possui conflito de horario.");
            return;
        }
        
        // busca motorista aleatorio disponivel
        Motorista motoristaCarona = Utilitarios.selecionarMotoristaAleatorio(motoristas, caronas, inicio, fim);
        
        if(motoristaCarona == null){
            System.out.println("Nenhum motorista disponivel no momento.");
            return;
        }
        
        //deu tudo certo se chegou aqui
        Carona carona = new Carona(passageiroCarona, motoristaCarona, origem, destino, inicio, fim);
        caronas.add(carona);
        passageiroCarona.setTaEmCarona(true);
        motoristaCarona.setDisponivel(false);
        System.out.println("Carona cadastrada com sucesso!");
    }

    
    
    // 12) AGENDAR CARONA: CADASTRO NO FUTURO.
    public void agendarCarona() {

        atualizarStatusUsuarios();
        System.out.println("=== AGENDAMENTO DE CARONA ===");

        System.out.print("Digite o CPF do passageiro: ");
        String cpf = leitor.nextLine();
        Passageiro passageiroCarona = Utilitarios.encontraPassageiroCpf(passageiros, cpf);

        // passageiro nao encontrado
        if (passageiroCarona == null) {
            System.out.println("Passageiro nao encontrado.");
            return;
        }

        // passageiro em andamento
        if (passageiroCarona.taEmCarona()) {
            System.out.println("Passageiro ja esta em uma carona.");
            return;
        }

        // origem e destino
        System.out.println("=== ORIGEM ===");
        Endereco origem = cadastrarEndereco();
        System.out.println("=== DESTINO ===");
        Endereco destino = cadastrarEndereco();
        if (origem.getCep().equals(destino.getCep())) {
            System.out.println("Origem e destino nao podem ser iguais.");
            return;
        }

        // DATA E HORA FUTURA DA CARONA 
        int mes = Utilitarios.lerInt("Digite o mes: ");
        while(mes < 1 || mes > 12) {
            mes = Utilitarios.lerInt("Mes invalido. Digite um valor entre 1 e 12: ");
        }

        int dia = Utilitarios.lerInt("Digite o dia: ");
        while(dia < 1 || dia > 31) {
            dia = Utilitarios.lerInt("Dia invalido. Digite um valor entre 1 e 31:");
        }

        int hora = Utilitarios.lerInt("Digite a hora: ");
        while(hora < 0 || hora > 23) {
            hora = Utilitarios.lerInt("Hora invalida. Digite um valor entre 0 e 23: ");
        }

        int minuto = Utilitarios.lerInt("Digite os minutos: ");
        while(minuto < 0 || minuto > 59) {
            minuto = Utilitarios.lerInt("Minuto invalido. Digite um valor entre 0 e 59: ");
        }

        LocalDateTime inicio = LocalDateTime.of(2026, mes, dia, hora, minuto);

        // precisa ser futura
        if (!inicio.isAfter(LocalDateTime.now())) {
            System.out.println("A carona deve ser agendada para o futuro.");
            return;
        }

        // duracao aleatoria
        Random random = new Random();
        int duracao = random.nextInt(3) + 1;
        LocalDateTime fim = inicio.plusHours(duracao);

        // conflito passageiro
        if (Utilitarios.passageiroTemConflito(passageiroCarona, caronas, inicio, fim)) {
            System.out.println("Passageiro possui conflito de horario.");
            System.out.println("");
            return;
        }

        // busca motorista aleatorio disponivel
        Motorista motoristaCarona = Utilitarios.selecionarMotoristaAleatorio(motoristas, caronas, inicio, fim);

        if (motoristaCarona == null) {
            System.out.println("Nenhum motorista disponivel.");
            System.out.println("");
            return;
        }

        // deu tudo certo se chegou aqui
        Carona carona = new Carona(passageiroCarona, motoristaCarona, origem, destino, inicio, fim);
        caronas.add(carona);
        System.out.println("Carona agendada com sucesso!");
        System.out.println("");
    }
    
    
    
    // 13 ) EXIBIR AGENDAMENTOS DE CARONAS
    public void exibirAgendamentosCaronas() {
        atualizarStatusUsuarios();
        if (caronas.isEmpty()) {
            System.out.println("Nenhuma carona agendada.");
            return;
        }

        System.out.println("=== AGENDAMENTOS DE CARONA ===");

        for (Carona c : caronas) {
            if (c.getStatus().equals("AGENDADA")) {
                System.out.println("------------------");
                System.out.println("Passageiro: " + c.getPassageiro().getNome());
                System.out.println("Motorista: " + c.getMotorista().getNome());
                System.out.println("Origem: " + c.getOrigem().getNomeLogradouro() + ", " + c.getOrigem().getCidade());
                System.out.println("Destino: " + c.getDestino().getNomeLogradouro() + ", " + c.getDestino().getCidade());
                System.out.println("Inicio: " + c.getInicio());
                System.out.println("Fim: " + c.getFim());
                System.out.println("Status: " + c.getStatus());
                System.out.println("");
            }
        }
    }
    
    
    
    // 14)ATUALIZAR AGENDAMENTO DE CARONAS
    public void atualizarAgendamentoCaronas() {
        atualizarStatusUsuarios();
        System.out.println("Agendamentos atualizados com sucesso!");
        System.out.println("");
    }

    
    
    // 15) VERIFICAR STATUS DE UMA CARONA
    public void verificarStatusCarona() {
        atualizarStatusUsuarios();

        System.out.print("Digite CPF do passageiro: ");
        String cpf = leitor.nextLine();

        for (Carona c : caronas) {

            if (c.getPassageiro().getCpf().equals(cpf)) {
                System.out.println("Status: " + c.getStatus());
                return;
            }
        }
        System.out.println("Carona nao encontrada.");
    }
    
    
    
    // 16) EXIBIR CARONAS EM ANDAMENTO
    public void exibirCaronasEmAndamento() {
        atualizarStatusUsuarios();
        if (caronas.isEmpty()) {
            System.out.println("Nenhuma carona em andamento.");
            return;
        }

        System.out.println("=== CARONAS EM ANDAMENTO ===");

        for (Carona c : caronas) {
            if (c.getStatus().equals("ANDAMENTO")) {
                System.out.println("------------------");
                System.out.println("Passageiro: " + c.getPassageiro().getNome());
                System.out.println("Motorista: " + c.getMotorista().getNome());
                System.out.println("Origem: " + c.getOrigem().getNomeLogradouro() + ", " + c.getOrigem().getCidade());
                System.out.println("Destino: " + c.getDestino().getNomeLogradouro() + ", " + c.getDestino().getCidade());
                System.out.println("Inicio: " + c.getInicio());
                System.out.println("Fim: " + c.getFim());
                System.out.println("Status: " + c.getStatus());
            }
        }
    }

    
    
    // 17) EXIBIR CARONAS FINALIZADAS
    public void exibirCaronasFinalizadas() {
        atualizarStatusUsuarios();
        if (caronas.isEmpty()) {
            System.out.println("Nenhuma carona finalizada.");
            return;
        }

        System.out.println("=== CARONAS FINALIZADAS ===");

        for (Carona c : caronas) {
            if (c.getStatus().equals("FINALIZADA")) {
                System.out.println("------------------");
                System.out.println("Passageiro: " + c.getPassageiro().getNome());
                System.out.println("Motorista: " + c.getMotorista().getNome());
                System.out.println("Origem: " + c.getOrigem().getNomeLogradouro() + ", " + c.getOrigem().getCidade());
                System.out.println("Destino: " + c.getDestino().getNomeLogradouro() + ", " + c.getDestino().getCidade());
                System.out.println("Inicio: " + c.getInicio());
                System.out.println("Fim: " + c.getFim());
                System.out.println("Status: " + c.getStatus());
            }
        }
    }
    //          *****************FIM METODOS CARONA******************
    //          ***************************************************** 
    
    
    // ================== FIM DOS METODOS PRINCIPAIS ========================
    // ======================================================================
    // ======================================================================
    
    





    
    // ===================== AUXILIARES PRA SISTEMA =========================
    // ======================================================================
    // ======================================================================



    //ATUALIZADOR DE STATUS GERAL: SEMPRE CHAMA ANTES DE COISA IMPORTANTE
    private void atualizarStatusUsuarios() {
        LocalDateTime agora = LocalDateTime.now();

        // libera todos primeiro
        for (Motorista m : motoristas) {
            m.setDisponivel(true);
        }

        for (Passageiro p : passageiros) {
            p.setTaEmCarona(false);
        }

        // verifica caronas
        for (Carona c : caronas) {

            // AGENDADA
            if (agora.isBefore(c.getInicio())) {
                c.setStatus("AGENDADA");
            } // ANDAMENTO
            else if ((agora.isEqual(c.getInicio()) || agora.isAfter(c.getInicio())) && agora.isBefore(c.getFim())) {

                c.setStatus("ANDAMENTO");

                c.getPassageiro().setTaEmCarona(true);

                c.getMotorista().setDisponivel(false);
            } // FINALIZADA
            else {
                c.setStatus("FINALIZADA");
            }
        }
    }
    
    
    
    // METODO DE CADASTRO DE ENDERECO: SERA USADO POR MOTORISTA + PASSAGEIRO
    private Endereco cadastrarEndereco() {
        System.out.println("--- Endereco ---");

        String tipoLogradouro = escolherTipoLogradouro();

        System.out.print("Nome logradouro: ");
        String nomeLogradouro = leitor.nextLine();

        int numero = Utilitarios.lerInt("Numero: ");

        System.out.print("Bairro: ");
        String bairro = leitor.nextLine();

        System.out.print("Cidade: ");
        String cidade = leitor.nextLine();

        System.out.print("Estado: ");
        String estado = leitor.nextLine();

        System.out.print("Pais: ");
        String pais = leitor.nextLine();

        System.out.print("CEP: ");
        String cep = leitor.nextLine();

        System.out.println("----------------------------");

        return new Endereco(tipoLogradouro, nomeLogradouro, numero, bairro, cidade, estado, pais, cep);
    }



    //METODO PRA IMPOR AS RESTRICOES DO TIPO DE LOGRADOURO
    private String escolherTipoLogradouro() {
        System.out.println("Escolha o tipo de logradouro:");
        System.out.println("1 - Rua");
        System.out.println("2 - Avenida");
        System.out.println("3 - Alameda");
        System.out.println("4 - Praca");
        System.out.println("5 - Travessa");
        System.out.println("6 - Rodovia");
        System.out.println("7 - Estrada");
        System.out.println("8 - Beco");
        System.out.println("9 - Balneario");
        System.out.println("10 - Bosque");
        System.out.println("11 - Cais");
        System.out.println("12 - Calcada");
        System.out.println("13 - Largo");
        System.out.println("14 - Viaduto");
        System.out.println("15 - Viela");
        System.out.println("16 - Passarela");

        int opcao = Utilitarios.lerInt("Digite a opcao: ");

        switch (opcao) {
            case 1:
                return "Rua";
            case 2:
                return "Avenida";
            case 3:
                return "Alameda";
            case 4:
                return "Praca";
            case 5:
                return "Travessa";
            case 6:
                return "Rodovia";
            case 7:
                return "Estrada";
            case 8: 
                return "Beco";
            case 9:
                return "Balneario";
            case 10: 
                return "Bosque";
            case 11:
                return "Cais";
            case 12:
                return "Calcada";
            case 13:
                return "Largo";
            case 14:
                return "Viaduto";
            case 15:
                return "Viela";
            case 16:
                return "Passarela";

            default:
                System.out.println("Opcao invalida. Usando 'Rua' como padrao.");
                return "Rua";
        }
    }
    


    // METODO DE CADASTRO DE VEICULO: SÓ SERA USADO PELO MOTORISTA
    private Veiculo cadastrarVeiculo() {
        System.out.println("--- Veiculo ---");

        System.out.print("Nome do veiculo: ");
        String nome = leitor.nextLine();

        System.out.print("Modelo: ");
        String modelo = leitor.nextLine();

        System.out.print("Placa: ");
        String placa = leitor.nextLine();

        System.out.print("Chassi: ");
        String chassi = leitor.nextLine();

        int ano = Utilitarios.lerInt("Ano: ");

        System.out.print("Cor: ");
        String cor = leitor.nextLine();

        System.out.println("----------------------------");

        Veiculo v1 = new Veiculo(nome, modelo, placa, chassi, ano, cor);
        if (v1.getAnoFabricacao() == 0) {
            System.out.println("Veiculo muito antigo para a plataforma. Cadastro cancelado.");
            return null;
        } else {
            return v1;
        }
    }
    
    
    
    // METODO DE EDICAO DE ENDERECO: USADO TANTO PARA MOTORISTA E PASSAGEIRO
    public void editarEnderecoPessoa(Pessoa p1) {
        int opEndereco = 99;

        while (opEndereco != 0) {

            System.out.println("Digite 1 para editar o tipo de logradouro.");
            System.out.println("Digite 2 para editar o nome do logradouro.");
            System.out.println("Digite 3 para editar o numero.");
            System.out.println("Digite 4 para editar o bairro.");
            System.out.println("Digite 5 para editar a cidade.");
            System.out.println("Digite 6 para editar o estado.");
            System.out.println("Digite 7 para editar o pais.");
            System.out.println("Digite 8 para editar o CEP.");
            System.out.println("Digite 0 para sair.");

            opEndereco = Utilitarios.lerInt("Digite: ");

            Endereco e = p1.getEndereco();

            switch (opEndereco) {

                case 1:
                    System.out.print("Novo tipo de logradouro: ");
                    e.setTipoLogradouro(leitor.nextLine());
                    break;

                case 2:
                    System.out.print("Novo nome do logradouro: ");
                    e.setNomeLogradouro(leitor.nextLine());
                    break;

                case 3:
                    e.setNumeroMoradia(Utilitarios.lerInt("Novo numero: "));
                    break;

                case 4:
                    System.out.print("Novo bairro: ");
                    e.setBairro(leitor.nextLine());
                    break;

                case 5:
                    System.out.print("Nova cidade: ");
                    e.setCidade(leitor.nextLine());
                    break;

                case 6:
                    System.out.print("Novo estado: ");
                    e.setEstado(leitor.nextLine());
                    break;

                case 7:
                    System.out.print("Novo pais: ");
                    e.setPais(leitor.nextLine());
                    break;

                case 8:
                    System.out.print("Novo CEP: ");
                    e.setCep(leitor.nextLine());
                    break;

                case 0:
                    System.out.println("Saindo da edicao de endereco...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }

    
    
    // EDICAO DE VEICULO: USADO SO POR MOTOR OBVIAMENTE
    public void editarVeiculoMotorista(Motorista m) {
        int opVeiculo = 99;

        while (opVeiculo != 0) {

            System.out.println("Digite 1 para editar o nome do veiculo.");
            System.out.println("Digite 2 para editar o modelo do veiculo.");
            System.out.println("Digite 3 para editar o ano de fabricacao do veiculo.");
            System.out.println("Digite 4 para editar a cor do veiculo.");
            System.out.println("Digite 0 para sair.");

            opVeiculo = Utilitarios.lerInt("Digite: ");

            Veiculo v = m.getVeiculo();

            switch (opVeiculo) {

                case 1:
                    System.out.print("Novo nome do veiculo: ");
                    v.setNomeVeiculo(leitor.nextLine());
                    break;

                case 2:
                    System.out.print("Novo modelo do veiculo: ");
                    v.setModeloVeiculo(leitor.nextLine());
                    break;

                case 3:
                    v.setAnoFabricacao(Utilitarios.lerInt("Novo ano de fabricacao: "));
                    break;

                case 4:
                    System.out.print("Nova cor do veiculo: ");
                    v.setCorVeiculo(leitor.nextLine());
                    break;

                case 0:
                    System.out.println("Saindo da edicao de veiculo...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        }
    }



    // ===================== FIM DOS AUXILIARES =============================
    // ======================================================================
    // ======================================================================
}

// 1) Cadastrar Motorista **OK
// 2) Exibir Motoristas Cadastrados **OK
// 3) Exibir Dados de um Motorista **OK
// 4) Deletar um Motorista **OK
// 5) Editar Dados de um Motorista **OK
// 6) Cadastrar um Passageiro **OK
// 7) Exibir Passageiros Cadastrados **OK
// 8) Exibir Dados de um Passageiro **OK
// 9) Deletar um Passageiro **OK
// 10)Editar Dados de um Passageiro **OK
// 11)Cadastrar uma Carona **OK
// 12)Agendar uma Carona **OK
// 13)Exibir Agendamentos de Caronas **OK
// 14)Atualizar Agendamento de Caronas **OK
// 15)Verificar Status de uma Carona **OK
// 16)Exibir Caronas em Andamento **OK
// 17)Exibir Caronas Finalizadas **OK
// 18)Finalizar
