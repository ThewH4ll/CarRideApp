package br.ufjf.projetopoo;
import br.ufjf.projetopoo.sistema.Utilitarios;
import br.ufjf.projetopoo.sistema.Sistema;

public class ProjetoPOO {

    public static void main(String[] args) {
        Sistema aplicativo = new Sistema();
        aplicativo.carregarMotoristasCSV();
        aplicativo.carregarPassageirosCSV();
        menu(aplicativo);
    }

    private static void menu(Sistema aplicativo) {
        int opcao;
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== MENU DE OPCOES ===");
            System.out.println("1 - Cadastrar motorista");
            System.out.println("2 - Exibir motoristas cadastrados");
            System.out.println("3 - Exibir dados de um motorista");
            System.out.println("4 - Deletar motorista cadastrado");
            System.out.println("5 - Editar dados de um motorista");
            System.out.println("6 - Cadastrar passageiro");
            System.out.println("7 - Exibir passageiros cadastrados");
            System.out.println("8 - Exibir dados de um passageiro");
            System.out.println("9 - Deletar passageiro cadastrado");
            System.out.println("10 - Editar dados de um passageiro");
            System.out.println("11 - Cadastrar carona");
            System.out.println("12 - Agendar carona");
            System.out.println("13 - Exibir agendamentos de caronas");
            System.out.println("14 - Atualizar agendamento de caronas");
            System.out.println("15 - Verificar status de uma carona");
            System.out.println("16 - Exibir caronas em andamento");
            System.out.println("17 - Exibir caronas finalizadas");
            System.out.println("0 - Sair");

            opcao = Utilitarios.lerInt("Digite a opcao: ");
            System.out.println("");

            switch (opcao) {
                case 1:
                    aplicativo.cadastrarMotorista();
                    break;
                case 2:
                    aplicativo.exibirMotoristas();
                    break;
                case 3:
                    aplicativo.exibirDadosMotorista();
                    break;
                case 4:
                    aplicativo.deletarMotorista();
                    break;
                case 5:
                    aplicativo.editarDadosMotorista();
                    break;
                case 6:
                    aplicativo.cadastrarPassageiro();
                    break;
                case 7:
                    aplicativo.exibirPassageiros();
                    break;
                case 8:
                    aplicativo.exibirDadosPassageiro();
                    break;
                case 9:
                    aplicativo.deletarPassageiro();
                    break;
                case 10:
                    aplicativo.editarDadosPassageiro();
                    break;
                case 11:
                    aplicativo.cadastrarCarona();
                    break;
                case 12:
                    aplicativo.agendarCarona();
                    break;
                case 13:
                    aplicativo.exibirAgendamentosCaronas();
                    break;
                case 14:
                    aplicativo.atualizarAgendamentoCaronas();
                    break;
                case 15:
                    aplicativo.verificarStatusCarona();
                    break;
                case 16:
                    aplicativo.exibirCaronasEmAndamento();
                    break;
                case 17:
                    aplicativo.exibirCaronasFinalizadas();
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Obrigado!");
                    continuar = false;
                    continue;
                default:
                    System.out.println("Opcao invalida.");
                    continue;
            }

            if (opcao != 0) {
                int voltar = Utilitarios.lerInt("\nDeseja voltar ao menu? 1-Sim 0-Nao: ");
                if (voltar != 1) {
                    System.out.println("Saindo do sistema. Obrigado!");
                    continuar = false;
                }
            }
        }
    }
}
