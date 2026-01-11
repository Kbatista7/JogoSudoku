
    import java.util.Random;
import java.util.Scanner;

    public class JogoSudoku {
        private int[][] tabuleiro;
        private int[][] tabuleiroInicial;
        private boolean jogoIniciado;
        private int espacosVazios;
        private static final int TAMANHO = 9;
        private Scanner scanner;

        public JogoSudoku() {
            tabuleiro = new int[TAMANHO][TAMANHO];
            tabuleiroInicial = new int[TAMANHO][TAMANHO];
            jogoIniciado = false;
            scanner = new Scanner(System.in);
        }

        public void iniciar() {
            System.out.println("===========================================");
            System.out.println("       BEM-VINDO AO JOGO DE SUDOKU!");
            System.out.println("===========================================\n");

            while (true) {
                exibirMenu();
                int opcao = lerOpcao();

                switch (opcao) {
                    case 1:
                        iniciarNovoJogo();
                        break;
                    case 2:
                        colocarNumero();
                        break;
                    case 3:
                        removerNumero();
                        break;
                    case 4:
                        verificarJogo();
                        break;
                    case 5:
                        verificarStatus();
                        break;
                    case 6:
                        limparJogo();
                        break;
                    case 7:
                        finalizarJogo();
                        return;
                    default:
                        System.out.println("❌ Opção inválida! Tente novamente.\n");
                }
            }
        }

        private void exibirMenu() {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║            MENU PRINCIPAL              ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Iniciar novo jogo                   ║");
            System.out.println("║ 2. Colocar um número                   ║");
            System.out.println("║ 3. Remover um número                   ║");
            System.out.println("║ 4. Verificar jogo                      ║");
            System.out.println("║ 5. Verificar status do jogo            ║");
            System.out.println("║ 6. Limpar jogo (remover números)       ║");
            System.out.println("║ 7. Finalizar o jogo                    ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");
        }

        private int lerOpcao() {
            try {
                return scanner.nextInt();
            } catch (Exception e) {
                scanner.nextLine(); // Limpa o buffer
                return -1;
            }
        }

        private void iniciarNovoJogo() {
            System.out.println("\n🎮 INICIANDO NOVO JOGO...");

            // Gera um tabuleiro de Sudoku válido
            gerarTabuleiroCompleto();

            // Remove alguns números para criar o desafio
            System.out.print("Escolha a dificuldade (1-Fácil, 2-Médio, 3-Difícil): ");
            int dificuldade = lerOpcao();

            int numerosRemover = 40; // Médio
            if (dificuldade == 1) numerosRemover = 30; // Fácil
            else if (dificuldade == 3) numerosRemover = 50; // Difícil

            removerNumerosAleatorios(numerosRemover);

            // Copia o tabuleiro inicial
            for (int i = 0; i < TAMANHO; i++) {
                for (int j = 0; j < TAMANHO; j++) {
                    tabuleiroInicial[i][j] = tabuleiro[i][j];
                }
            }

            jogoIniciado = true;
            espacosVazios = numerosRemover;

            System.out.println("\n✅ Novo jogo iniciado com sucesso!");
            System.out.println("📊 Números para preencher: " + espacosVazios);
            exibirTabuleiro();
        }

        private void gerarTabuleiroCompleto() {
            // Limpa o tabuleiro
            for (int i = 0; i < TAMANHO; i++) {
                for (int j = 0; j < TAMANHO; j++) {
                    tabuleiro[i][j] = 0;
                }
            }

            // Preenche o tabuleiro usando backtracking
            preencherTabuleiro(0, 0);
        }

        private boolean preencherTabuleiro(int linha, int coluna) {
            if (linha == TAMANHO) {
                return true; // Tabuleiro completo
            }

            int proxLinha = (coluna == TAMANHO - 1) ? linha + 1 : linha;
            int proxColuna = (coluna == TAMANHO - 1) ? 0 : coluna + 1;

            // Cria array de números aleatórios de 1 a 9
            int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9};
            embaralhar(numeros);

            for (int num : numeros) {
                if (validarMovimento(linha, coluna, num)) {
                    tabuleiro[linha][coluna] = num;

                    if (preencherTabuleiro(proxLinha, proxColuna)) {
                        return true;
                    }

                    tabuleiro[linha][coluna] = 0;
                }
            }

            return false;
        }

        private void embaralhar(int[] array) {
            Random random = new Random();
            for (int i = array.length - 1; i > 0; i--) {
                int index = random.nextInt(i + 1);
                int temp = array[index];
                array[index] = array[i];
                array[i] = temp;
            }
        }

        private void removerNumerosAleatorios(int quantidade) {
            Random random = new Random();
            int removidos = 0;

            while (removidos < quantidade) {
                int linha = random.nextInt(TAMANHO);
                int coluna = random.nextInt(TAMANHO);

                if (tabuleiro[linha][coluna] != 0) {
                    tabuleiro[linha][coluna] = 0;
                    removidos++;
                }
            }
        }

        private void colocarNumero() {
            if (!jogoIniciado) {
                System.out.println("\n⚠️  Você precisa iniciar um jogo primeiro!\n");
                return;
            }

            System.out.println("\n📝 COLOCAR NÚMERO");
            System.out.print("Digite o número a ser colocado (1-9): ");
            int numero = lerOpcao();

            if (numero < 1 || numero > 9) {
                System.out.println("❌ Número inválido! Digite um número entre 1 e 9.\n");
                return;
            }

            System.out.print("Digite a linha (1-9): ");
            int linha = lerOpcao() - 1;

            System.out.print("Digite a coluna (1-9): ");
            int coluna = lerOpcao() - 1;

            if (linha < 0 || linha >= TAMANHO || coluna < 0 || coluna >= TAMANHO) {
                System.out.println("❌ Posição inválida! Use valores entre 1 e 9.\n");
                return;
            }

            // Verifica se a posição já estava preenchida no início
            if (tabuleiroInicial[linha][coluna] != 0) {
                System.out.println("❌ Esta posição já está preenchida e não pode ser alterada!\n");
                return;
            }

            // Verifica se a posição já tem um número
            if (tabuleiro[linha][coluna] != 0) {
                System.out.println("❌ Esta posição já contém o número " + tabuleiro[linha][coluna] + "!\n");
                return;
            }

            tabuleiro[linha][coluna] = numero;
            espacosVazios--;

            System.out.println("✅ Número " + numero + " colocado na posição (" + (linha + 1) + ", " + (coluna + 1) + ")");
            exibirTabuleiro();
        }

        private void removerNumero() {
            if (!jogoIniciado) {
                System.out.println("\n⚠️  Você precisa iniciar um jogo primeiro!\n");
                return;
            }

            System.out.println("\n🗑️  REMOVER NÚMERO");
            System.out.print("Digite a linha do número a remover (1-9): ");
            int linha = lerOpcao() - 1;

            System.out.print("Digite a coluna do número a remover (1-9): ");
            int coluna = lerOpcao() - 1;

            if (linha < 0 || linha >= TAMANHO || coluna < 0 || coluna >= TAMANHO) {
                System.out.println("❌ Posição inválida! Use valores entre 1 e 9.\n");
                return;
            }

            // Verifica se a posição fazia parte do jogo inicial
            if (tabuleiroInicial[linha][coluna] != 0) {
                System.out.println("❌ Não é possível remover números fixos do jogo!\n");
                return;
            }

            if (tabuleiro[linha][coluna] == 0) {
                System.out.println("⚠️  Esta posição já está vazia!\n");
                return;
            }

            tabuleiro[linha][coluna] = 0;
            espacosVazios++;

            System.out.println("✅ Número removido da posição (" + (linha + 1) + ", " + (coluna + 1) + ")");
            exibirTabuleiro();
        }

        private void verificarJogo() {
            if (!jogoIniciado) {
                System.out.println("\n⚠️  Você precisa iniciar um jogo primeiro!\n");
                return;
            }

            System.out.println("\n🔍 VERIFICANDO JOGO...\n");
            exibirTabuleiro();

            boolean valido = true;

            // Verifica se ainda há espaços vazios
            if (espacosVazios > 0) {
                System.out.println("⚠️  O jogo ainda não está completo!");
                System.out.println("📊 Espaços vazios restantes: " + espacosVazios + "\n");
                return;
            }

            // Verifica linhas
            for (int i = 0; i < TAMANHO; i++) {
                if (!verificarLinha(i)) {
                    System.out.println("❌ Erro na linha " + (i + 1));
                    valido = false;
                }
            }

            // Verifica colunas
            for (int j = 0; j < TAMANHO; j++) {
                if (!verificarColuna(j)) {
                    System.out.println("❌ Erro na coluna " + (j + 1));
                    valido = false;
                }
            }

            // Verifica subgrades 3x3
            for (int i = 0; i < TAMANHO; i += 3) {
                for (int j = 0; j < TAMANHO; j += 3) {
                    if (!verificarSubgrade(i, j)) {
                        System.out.println("❌ Erro na subgrade (" + (i/3 + 1) + ", " + (j/3 + 1) + ")");
                        valido = false;
                    }
                }
            }

            if (valido) {
                System.out.println("\n🎉🎉🎉 PARABÉNS! VOCÊ VENCEU! 🎉🎉🎉");
                System.out.println("✅ O jogo está completamente correto!\n");
            } else {
                System.out.println("\n❌ O jogo contém erros. Continue tentando!\n");
            }
        }

        private boolean verificarLinha(int linha) {
            boolean[] usado = new boolean[TAMANHO + 1];
            for (int j = 0; j < TAMANHO; j++) {
                int num = tabuleiro[linha][j];
                if (num != 0) {
                    if (usado[num]) return false;
                    usado[num] = true;
                }
            }
            return true;
        }

        private boolean verificarColuna(int coluna) {
            boolean[] usado = new boolean[TAMANHO + 1];
            for (int i = 0; i < TAMANHO; i++) {
                int num = tabuleiro[i][coluna];
                if (num != 0) {
                    if (usado[num]) return false;
                    usado[num] = true;
                }
            }
            return true;
        }

        private boolean verificarSubgrade(int linhaInicio, int colunaInicio) {
            boolean[] usado = new boolean[TAMANHO + 1];
            for (int i = linhaInicio; i < linhaInicio + 3; i++) {
                for (int j = colunaInicio; j < colunaInicio + 3; j++) {
                    int num = tabuleiro[i][j];
                    if (num != 0) {
                        if (usado[num]) return false;
                        usado[num] = true;
                    }
                }
            }
            return true;
        }

        private boolean validarMovimento(int linha, int coluna, int numero) {
            // Verifica linha
            for (int j = 0; j < TAMANHO; j++) {
                if (tabuleiro[linha][j] == numero) return false;
            }

            // Verifica coluna
            for (int i = 0; i < TAMANHO; i++) {
                if (tabuleiro[i][coluna] == numero) return false;
            }

            // Verifica subgrade 3x3
            int linhaInicio = (linha / 3) * 3;
            int colunaInicio = (coluna / 3) * 3;

            for (int i = linhaInicio; i < linhaInicio + 3; i++) {
                for (int j = colunaInicio; j < colunaInicio + 3; j++) {
                    if (tabuleiro[i][j] == numero) return false;
                }
            }

            return true;
        }

        private void verificarStatus() {
            if (!jogoIniciado) {
                System.out.println("\n📊 STATUS: Jogo não iniciado");
                System.out.println("💡 Selecione a opção 1 para iniciar um novo jogo.\n");
                return;
            }

            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║          STATUS DO JOGO                ║");
            System.out.println("╠════════════════════════════════════════╣");

            if (espacosVazios == 0) {
                System.out.println("║ Status: COMPLETO ✅                    ║");
            } else if (espacosVazios > 40) {
                System.out.println("║ Status: INICIADO 🎮                    ║");
            } else {
                System.out.println("║ Status: EM ANDAMENTO ⏳                ║");
            }

            System.out.println("║ Espaços vazios: " + String.format("%-23s", espacosVazios) + "║");
            System.out.println("║ Espaços preenchidos: " + String.format("%-17s", (81 - espacosVazios)) + "║");

            double percentual = ((81 - espacosVazios) * 100.0) / 81;
            System.out.println("║ Progresso: " + String.format("%.1f%%", percentual) + String.format("%-25s", "") + "║");
            System.out.println("╚════════════════════════════════════════╝\n");
        }

        private void limparJogo() {
            if (!jogoIniciado) {
                System.out.println("\n⚠️  Você precisa iniciar um jogo primeiro!\n");
                return;
            }

            System.out.println("\n🗑️  LIMPANDO JOGO...");
            System.out.print("Tem certeza que deseja remover todos os números inseridos? (S/N): ");

            scanner.nextLine(); // Limpa buffer
            String resposta = scanner.nextLine().trim().toUpperCase();

            if (resposta.equals("S") || resposta.equals("SIM")) {
                int removidos = 0;
                for (int i = 0; i < TAMANHO; i++) {
                    for (int j = 0; j < TAMANHO; j++) {
                        if (tabuleiroInicial[i][j] == 0 && tabuleiro[i][j] != 0) {
                            tabuleiro[i][j] = 0;
                            removidos++;
                        }
                    }
                }

                espacosVazios += removidos;
                System.out.println("✅ " + removidos + " números removidos com sucesso!");
                exibirTabuleiro();
            } else {
                System.out.println("❌ Operação cancelada.\n");
            }
        }

        private void finalizarJogo() {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║    Obrigado por jogar Sudoku! 👋       ║");
            System.out.println("║         Até a próxima! 🎮              ║");
            System.out.println("╚════════════════════════════════════════╝\n");
            scanner.close();
        }

        private void exibirTabuleiro() {
            System.out.println("\n┌───────┬───────┬───────┐");

            for (int i = 0; i < TAMANHO; i++) {
                if (i == 3 || i == 6) {
                    System.out.println("├───────┼───────┼───────┤");
                }

                System.out.print("│");
                for (int j = 0; j < TAMANHO; j++) {
                    if (tabuleiro[i][j] == 0) {
                        System.out.print(" ·");
                    } else {
                        // Destaca números fixos vs números inseridos
                        if (tabuleiroInicial[i][j] != 0) {
                            System.out.print(" " + tabuleiro[i][j]); // Números fixos
                        } else {
                            System.out.print(" " + tabuleiro[i][j]); // Números inseridos
                        }
                    }

                    if ((j + 1) % 3 == 0) {
                        System.out.print(" │");
                    }
                }
                System.out.println();
            }

            System.out.println("└───────┴───────┴───────┘");
            System.out.println("Legenda: · = vazio\n");
        }

        public static void main(String[] args) {
            JogoSudoku jogo = new JogoSudoku();
            jogo.iniciar();
        }
    }

