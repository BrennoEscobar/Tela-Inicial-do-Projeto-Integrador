import java.util.Scanner;  

public class ado {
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
        System.out.println("=== QUIZ DE FUTEBOL MULTIPLAYER ===");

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
        lista[0] = new Pergunta("Quem venceu a Copa do Mundo de 2002?",
                new String[]{"Brasil", "Alemanha", "Argentina", "França"}, 1);
        lista[1] = new Pergunta("Qual jogador é conhecido como 'O Rei do Futebol'?",
                new String[]{"Maradona", "Pelé", "Cristiano Ronaldo", "Messi"}, 2);
        lista[2] = new Pergunta("Qual clube tem mais títulos da Champions League?",
                new String[]{"Barcelona", "Real Madrid", "Milan", "Liverpool"}, 2);
        lista[3] = new Pergunta("Quem foi o artilheiro da Copa de 1994?",
                new String[]{"Romário", "Bebeto", "Batistuta", "Stoichkov"}, 4);
        lista[4] = new Pergunta("Qual país sediou a Copa de 2014?",
                new String[]{"Alemanha", "África do Sul", "Brasil", "Rússia"}, 3);
        lista[5] = new Pergunta("Quantas Copas o Brasil venceu?",
                new String[]{"3", "4", "5", "6"}, 3);
        lista[6] = new Pergunta("Quem é o maior artilheiro da história da Seleção Brasileira?",
                new String[]{"Pelé", "Romário", "Neymar", "Ronaldo"}, 3);
        lista[7] = new Pergunta("Qual clube brasileiro é conhecido como 'Timão'?",
                new String[]{"Flamengo", "Palmeiras", "Corinthians", "São Paulo"}, 3);
        lista[8] = new Pergunta("Quem venceu a Bola de Ouro em 2021?",
                new String[]{"Lewandowski", "Messi", "Cristiano Ronaldo", "Benzema"}, 2);
        lista[9] = new Pergunta("Qual seleção venceu a primeira Copa do Mundo em 1930?",
                new String[]{"Uruguai", "Brasil", "Itália", "Argentina"}, 1);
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
