import java.util.Scanner;

public class SudokuGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sudoku sudoku = new Sudoku();

        System.out.println("=== Bem-vindo ao Sudoku ===");
        System.out.println("Comandos:");
        System.out.println("- Para jogar:    l c n   (ex.: 0 2 4)");
        System.out.println("- Para apagar:   clear l c");
        System.out.println("- Para sair:     q");
        System.out.println();

        while (true) {
            sudoku.printBoard();
            System.out.print("Digite seu comando: ");

            if (!scanner.hasNextLine()) {
                System.out.println("\nSem entrada disponível em STDIN. "
                        + "Execute no terminal ou redirecione um arquivo de jogadas: java SudokuGame < moves.txt");
                break;
            }

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            if (line.equalsIgnoreCase("q") || line.equalsIgnoreCase("quit") || line.equalsIgnoreCase("exit")) {
                System.out.println("Saindo. Obrigado por jogar!");
                break;
            }

            // Comando de limpar célula: "clear l c"
            if (line.toLowerCase().startsWith("clear")) {
                String[] p = line.split("\\s+");
                if (p.length != 3) {
                    System.out.println("Uso: clear linha coluna (ex.: clear 0 2)");
                    continue;
                }
                try {
                    int r = Integer.parseInt(p[1]);
                    int c = Integer.parseInt(p[2]);
                    if (sudoku.clearCell(r, c)) {
                        System.out.println("Célula limpa com sucesso.");
                    } else {
                        System.out.println("Não foi possível limpar (coordenadas inválidas ou célula fixa).");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Coordenadas inválidas. Use números inteiros.");
                }
                continue;
            }

            // Jogada normal: "l c n"
            String[] parts = line.split("\\s+");
            if (parts.length != 3) {
                System.out.println("Entrada inválida. Informe: linha coluna número (ex.: 0 2 4) ou 'q' para sair.");
                continue;
            }

            try {
                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);
                int num = Integer.parseInt(parts[2]);

                if (row < 0 || row > 8 || col < 0 || col > 8 || num < 1 || num > 9) {
                    System.out.println("Fora do intervalo. Lin/Col: 0-8, Número: 1-9.");
                    continue;
                }

                if (sudoku.makeMove(row, col, num)) {
                    System.out.println("Jogada realizada com sucesso!");
                } else {
                    System.out.println("Jogada inválida (conflito, célula fixa ou coordenadas inválidas).");
                }

                if (sudoku.isSolved()) {
                    System.out.println();
                    sudoku.printBoard();
                    System.out.println("Parabéns! Você resolveu o Sudoku!");
                    break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Use números inteiros (ex.: 0 2 4).");
            }
        }

        scanner.close();
    }
}
