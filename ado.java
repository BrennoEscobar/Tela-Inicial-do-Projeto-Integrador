import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    static class Pergunta {
        String enunciado;
        String[] alternativas;
        int respostaCorreta;

        Pergunta(String enunciado, String[] alternativas, int respostaCorreta) {
            this.enunciado = enunciado;
            this.alternativas = alternativas;
            this.respostaCorreta = respostaCorreta;
        }
    }

    static class Jogador {
        String nome;
        int pontuacao;

        Jogador(String nome) {
            this.nome = nome;
            this.pontuacao = 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("      BEM-VINDO AO QUIZ DE FUTEBOL");
        System.out.println("==========================================");
        System.out.println("Jogo feito por:");
        System.out.println("Breno Escobar");
        System.out.println("Bernardo Santos");
        System.out.println("Guilherme Almeida");
        System.out.println("Gustavo Satel");
        System.out.println("Leonardo Silva");
        System.out.println("==========================================");

        System.out.print("Quantos jogadores vão participar (1 a 4)? ");
        int numJogadores = scanner.nextInt();
        scanner.nextLine();

        Jogador[] jogadores = new Jogador[numJogadores];
        for (int i = 0; i < numJogadores; i++) {
            System.out.print("Digite o nome do jogador " + (i+1) + ": ");
            jogadores[i] = new Jogador(scanner.nextLine());
        }

        Pergunta[] perguntas = criarPerguntas();

        for (int i = 0; i < perguntas.length; i++) {
            Pergunta p = perguntas[i];
            System.out.println("\n=== Pergunta " + (i+1) + " ===");
            System.out.println(p.enunciado);
            for (int j = 0; j < p.alternativas.length; j++) {
                System.out.println((j+1) + ") " + p.alternativas[j]);
            }

            int[] respostas = new int[numJogadores];

            for (int j = 0; j < numJogadores; j++) {
                System.out.print(jogadores[j].nome + ", sua resposta: ");
                respostas[j] = scanner.nextInt();
            }

            System.out.println("\n--- Resultado da Pergunta " + (i+1) + " ---");
            for (int j = 0; j < numJogadores; j++) {
                System.out.print(jogadores[j].nome + " escolheu " + respostas[j]);
                if (respostas[j] == p.respostaCorreta) {
                    jogadores[j].pontuacao++;
                    System.out.println(" Resposta correta! Pontos: " + jogadores[j].pontuacao);
                } else {
                    System.out.println(" Resposta errada! A resposta correta era: " + p.respostaCorreta +
                            " | Pontos: " + jogadores[j].pontuacao);
                }
            }
        }

        ordenarRanking(jogadores);
        System.out.println("\n=== RANKING FINAL ===");
        for (int i = 0; i < jogadores.length; i++) {
            System.out.println((i+1) + "º lugar: " + jogadores[i].nome +
                    " - Pontos: " + jogadores[i].pontuacao);
        }
    }

    public static Pergunta[] criarPerguntas() {
        Pergunta[] lista = new Pergunta[10];
        lista[0] = new Pergunta("Qual era o nome da Sociedade Esportiva Palmeiras em 1942?",
                new String[]{"Apenas Palmeiras", "Palestra", "Palestra Itália", "Palestra Brasileira"}, 3);
        lista[1] = new Pergunta("qual jogador era conhecido como o furacão de 70?",
                new String[]{"Harry kane", "Pelé", "Mané Garrincha", "Jairzinho"}, 4);
        lista[2] = new Pergunta("Na Copa de 1930, um jogador uruguaio fez história ao marcar um gol na final mesmo tendo apenas um braço (ele era amputado abaixo do cotovelo). Qual era o seu nome?",
                new String[]{"José Nasazzi", "Héctor Castro", "Pedro Cea", "Héctor Scarone"}, 2);
        lista[3] = new Pergunta("Antes da polêmica transferência de Figo do Barcelona para o Real Madrid em 2000, um dinamarquês fez o caminho inverso (Madrid para o Barça) em 1994, logo após vencer o campeonato espanhol. Quem foi?",
                new String[]{"Michael Laudrup", "Luis Enrique", "Bernd Schuster", "Gheorghe Hagi"}, 1);
        lista[4] = new Pergunta("Quando Neymar foi vendido do Barcelona para o PSG por 222 milhões de euros, o Santos recebeu uma quantia milionária graças ao Mecanismo de Solidariedade da FIFA. Qual foi o percentual aproximado que o clube formador teve direito nessa operação específica?",
                new String[]{"2%", "4%", "5%", "10%"}, 2);
        lista[5] = new Pergunta("Quem eliminou o Real Madrid na Champions de 2013",
                new String[]{"Bayern Munchën", "Barcelona", "Borussia Dortmund", "Chelsea"}, 3);
        lista[6] = new Pergunta("Qual a seleção foi campeã da copa de 1934?",
                new String[]{"Itália", "Uruguai", "Brasil", "Alemanha"}, 1);
        lista[7] = new Pergunta("Qual clube brasileiro conquistou a Tríplice Coroa em 2003?",
                new String[]{"Cruzeiro", "Corinthians", " São Paulo", "Flamengo"}, 1);
        lista[8] = new Pergunta("Contra qual time Pelé marcou o seu gol número 1000?",
                new String[]{"Corinthians", "Vasco da Gama", "Criciuma", "Flamengo"}, 2);
        lista[9] = new Pergunta("Quantas Champions League conquistou o Manchester United?",
                new String[]{"3", "4", "1", "0"}, 1);
        return lista;
    }

    public static void ordenarRanking(Jogador[] jogadores) {
        for (int i = 0; i < jogadores.length - 1; i++) {
            for (int j = 0; j < jogadores.length - i - 1; j++) {
                if (jogadores[j].pontuacao < jogadores[j+1].pontuacao) {
                    Jogador temp = jogadores[j];
                    jogadores[j] = jogadores[j+1];
                    jogadores[j+1] = temp;
                }
            }
        }
    }
}
