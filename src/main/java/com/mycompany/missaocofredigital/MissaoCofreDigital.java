package com.mycompany.missaocofredigital;

import java.util.Random;
import java.util.Scanner;

public class MissaoCofreDigital {

    // Scanner global
    static Scanner entrada = new Scanner(System.in);

    // Random global
    static Random random = new Random();

    // Variáveis do jogo
    static int vidas = 3;
    static int pontos = 0;

    public static void main(String[] args) {

        String jogar = "S";

        mostrarTelaInicial();

        // Loop principal do jogo
        while (vidas > 0 && jogar.equalsIgnoreCase("S")) {

            // Sorteios
            int cofreCorreto = random.nextInt(3) + 1;

            int armadilha;

            // Garante que a armadilha seja diferente do cofre correto
            do {
                armadilha = random.nextInt(3) + 1;
            } while (armadilha == cofreCorreto);

            int energia = random.nextInt(50) + 1;

            // Exibe status
            mostrarStatus(energia);

            // Exibe menu
            mostrarMenu();

            // Lê escolha do jogador
            int escolha = lerEscolha();

            // Verifica resultado
            verificarResultado(escolha, cofreCorreto, armadilha, energia);

            // Exibe status atualizado
            System.out.println("\nPontuação atual: " + pontos);
            System.out.println("Vidas restantes: " + vidas);

            // Pergunta se deseja continuar
            if (vidas > 0) {
                boolean entradaValida = false;

                while (!entradaValida) {
                    System.out.print("\nDeseja continuar? (S/N): ");
                    jogar = entrada.next().toUpperCase();

                    if (jogar.equals("S") || jogar.equals("N")) {
                        entradaValida = true;
                    } else {
                        System.out.println("Opção errada! Digite apenas S ou N.");
                    }
                }
            }
        }

        finalizarJogo();

        entrada.close();
    }

    // =========================================
    // TELA INICIAL
    // =========================================
    public static void mostrarTelaInicial() {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        MISSÃO COFRE DIGITAL         ║");
        System.out.println("║      Sistema de Invasão Hacker      ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("\nCarregando sistema...");

        for (int i = 0; i < 5; i++) {

            System.out.print("█");

            try {
                Thread.sleep(500);

            } catch (InterruptedException e) {

                System.out.println("\nErro no carregamento.");
            }
        }

        System.out.println("\nSistema iniciado com sucesso!");
    }

    // =========================================
    // STATUS DO JOGO
    // =========================================
    public static void mostrarStatus(int energia) {

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║             STATUS JOGO             ║");
        System.out.println("╠══════════════════════════════════════╣");

        System.out.printf("║ Vidas: %-29d║%n", vidas);
        System.out.printf("║ Pontuação: %-24d║%n", pontos);
        System.out.printf("║ Energia: %-26d║%n", energia);

        System.out.println("╚══════════════════════════════════════╝");
    }

    // =========================================
    // MENU DOS COFRES
    // =========================================
    public static void mostrarMenu() {

        System.out.println("\n╔════════════════════╗");
        System.out.println("║ ESCOLHA UM COFRE  ║");
        System.out.println("╠════════════════════╣");
        System.out.println("║ 1 - Cofre Vermelho║");
        System.out.println("║ 2 - Cofre Azul    ║");
        System.out.println("║ 3 - Cofre Verde   ║");
        System.out.println("╚════════════════════╝");
    }

    // =========================================
    // LEITURA E VALIDAÇÃO DA ESCOLHA
    // =========================================
    public static int lerEscolha() {

        int escolha;

        while (true) {

            System.out.print("Digite sua escolha: ");

            // Verifica se foi digitado número
            if (entrada.hasNextInt()) {

                escolha = entrada.nextInt();

                // Validação do intervalo
                if (escolha >= 1 && escolha <= 3) {

                    return escolha;

                } else {

                    System.out.println("Escolha inválida! Digite 1, 2 ou 3.");
                }

            } else {

                System.out.println("Entrada inválida! Digite apenas números.");
                entrada.next();
            }
        }
    }

    // =========================================
    // VERIFICA RESULTADO DA RODADA
    // =========================================
    public static void verificarResultado(int escolha,
                                          int cofreCorreto,
                                          int armadilha,
                                          int energia) {

        System.out.println();

        // Acertou o cofre correto
        if (escolha == cofreCorreto) {

            System.out.println("✔ CHIP SECRETO ENCONTRADO!");
            System.out.println("✔ Dados hackeados com sucesso!");

            pontos += energia;

        } else {

            System.out.println("✖ Cofre vazio!");
            vidas--;
        }

        // Verifica armadilha
        if (escolha == armadilha) {

            System.out.println("⚠ ALERTA DE SEGURANÇA!");
            System.out.println("⚠ Sistema detectou sua invasão!");

            vidas--;
        }
    }

    // =========================================
    // FINALIZAÇÃO DO JOGO
    // =========================================
    public static void finalizarJogo() {

        System.out.println("\n╔══════════════════════════════════════╗");

        if (pontos >= 100) {

            System.out.println("║         MISSÃO CONCLUÍDA!           ║");
            System.out.println("║      Você virou um Hacker Elite!    ║");

        } else {

            System.out.println("║              GAME OVER              ║");
        }

        System.out.printf("║ Pontuação Final: %-18d║%n", pontos);

        System.out.println("╚══════════════════════════════════════╝");

        // Encerra o processo
        System.exit(0);
    }
}