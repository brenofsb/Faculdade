import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static Scanner input = new Scanner(System.in);

    private static int lerInt(String msg){
        while(true){
            System.out.print(msg);
            String texto = input.nextLine();

            try{
                return Integer.parseInt(texto);
            } catch (NumberFormatException e){
                System.out.println("Entrada invalida, digite um numero inteiro");
            }
        }
    }

    private static SalaEstudo selecSala(ArrayList <SalaEstudo> salas){
        System.out.println("Salas disponiveis: ");

        for (int num = 0; num < salas.size(); num++){
            System.out.println((num + 1) + " - " + salas.get(num).cId());
        }

        int opcao = lerInt(": ");
        if (opcao < 1 || opcao > salas.size()){
            System.out.println("Sala inexistente");
            return null;
        }

        return salas.get(opcao - 1);
    }

    private static void entrada(ArrayList <SalaEstudo> salas){
        SalaEstudo sala = selecSala(salas);

        if (sala == null){
            return;
        } 

        int quant = lerInt("Quantidade pessoas: ");

        try{
            sala.entrar(quant);
            System.out.println("Entrada registrada com sucesso");
        } catch (OperacaoSalaException e){
            System.out.println("Recusado: " + e.getMessage());
        }
    }

    private static void saida(ArrayList <SalaEstudo> salas){
        SalaEstudo sala = selecSala(salas);

        if (sala == null){
            return;
        }

        int quant = lerInt("Quantidade de pessoas: ");

        try{
            sala.sair(quant);
            System.out.println("Saida registrada com sucesso");
        } catch (OperacaoSalaException e){
            System.out.println("Recusado: " + e.getMessage());
        }
    }

    private static void cSalas(ArrayList <SalaEstudo> salas){
        SalaEstudo sala = selecSala(salas);

        if (sala == null){
            return;
        }

        System.out.println("Identificacao: " + sala.cId());
        System.out.println("Capacidade: " + sala.cCapac());
        System.out.println("Ocupacao atual: " + sala.cOcupa());
        System.out.println("Vagas livres: " + sala.cVagaLivre());
    }

    private static void ligarProjetor(ArrayList <SalaEstudo> salas){
        SalaEstudo sala = selecSala(salas);

        if (sala == null){
            return;
        }

        if (! (sala instanceof ComProjetor)){
            System.out.println("Essa sala nao possui projetor");
            return;
        }

        ComProjetor projetor = (ComProjetor) sala;

        try{
            projetor.ligarProjetor();
            System.out.println("Projetor ligado na sala: " + sala.cId());
        } catch (OperacaoSalaException e){
            System.out.println("Recusado: " + e.getMessage());
        }
    }

    private static void altTempo(){
        int novo = lerInt("Escreva o novo tempo maximo: ");

        try{
            SalaEstudo.altTempo(novo);
            System.out.println("Tempo maximo alterado para: " + SalaEstudo.cTempoMax());
        } catch (OperacaoSalaException e){
            System.out.println("Recusado: " + e.getMessage());
        }
    }

    private static void info(){
        System.out.println("Tempo maximo de todas as salas: " + SalaEstudo.cTempoMax());
        System.out.println("Total de salas criadas: " + SalaEstudo.cTotalSalas());
    }

    private static void cadastSala(ArrayList <SalaEstudo> salas){
        System.out.println("Tipo de sala: ");
        System.out.println("1- Silenciosa");
        System.out.println("2- Multimidia");
        System.out.println("3- Laboratorio");

        int tipo = lerInt(": ");
        if (tipo < 1 || tipo > 3){
            System.out.println("Tipo invalido");
            return;
        }
        
        System.out.print("Identificacao: ");
        String id = input.nextLine();

        int capac = lerInt("Capacidade: ");

        try{
            if (tipo == 1){
                salas.add(new SalaSilenciosa(id, capac));
            }
            if (tipo == 2){
                salas.add(new SalaMultimidia(id, capac));
            }
            if (tipo == 3){
                salas.add(new SalaLaboratorio(id, capac));
            }

            System.out.println("Sala cadastrada com sucesso");
        } catch (OperacaoSalaException e){
            System.out.println("Recusado: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ArrayList <SalaEstudo> salas = new ArrayList<>();

        try{
            salas.add(new SalaSilenciosa("Silenciosa 1", 2));
            salas.add(new SalaMultimidia("Multimidia 1", 4));
            salas.add(new SalaLaboratorio("Laboratorio 1", 4));
        } catch (OperacaoSalaException e){
            System.out.println("Recusado: " + e.getMessage());
            return;
        }

        int opcao;
        do {
            System.out.println("== Menu ==");
            System.out.println("1- Registrar entrada");
            System.out.println("2- Registrar saida");
            System.out.println("3- Consultar uma sala");
            System.out.println("4- Ligar o projetor");
            System.out.println("5- Alterar tempo maximo");
            System.out.println("6- Consultar informacoes gerais");
            System.out.println("7- Cadastrar salas novas");
            System.out.println("0- Sair");

            opcao = lerInt(": ");

            switch (opcao) {
                case 1:
                    entrada(salas);
                    break;
                case 2:
                    saida(salas);
                    break;
                case 3:
                    cSalas(salas);
                    break;
                case 4:
                    ligarProjetor(salas);
                    break;
                case 5:
                    altTempo();
                    break;
                case 6:
                    info();
                    break;
                case 7:
                    cadastSala(salas);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida! Tente novamente");
            }
        } while (opcao != 0);
    }
}
