import java.util.Scanner;

class Sudoku {
    private int[][] board;
    private final int SIZE = 9;

    public Sudoku() {
        // Tabuleiro exemplo (0 = vazio)
        board = new int[][] {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
    }

    // Exibir tabuleiro formatado
    public void printBoard() {
        for (int i = 0; i < SIZE; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < SIZE; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(board[i][j] == 0 ? ". " : board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Validar jogada
    public boolean isValidMove(int row, int col, int num) {
        // Linha
        for (int j = 0; j < SIZE; j++) {
            if (board[row][j] == num) return false;
        }
        // Coluna
        for (int i = 0; i < SIZE; i++) {
            if (board[i][col] == num) return false;
        }
        // Quadrante 3x3
        int startRow = row - row % 3;
        int startCol = col - col % 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }
        return true;
    }

    // Inserir número
    public boolean makeMove(int row, int col, int num) {
        if (board[row][col] == 0 && isValidMove(row, col, num)) {
            board[row][col] = num;
            return true;
        }
        return false;
    }

    // Verificar se está resolvido
    public boolean isSolved() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) return false;
            }
        }
        return true;
    }
}

public class SudokuGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sudoku sudoku = new Sudoku();

        System.out.println("=== Bem-vindo ao Sudoku ===");

        while (!sudoku.isSolved()) {
            sudoku.printBoard();
            System.out.print("Digite linha (0-8), coluna (0-8) e número (1-9): ");
            
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            int num = scanner.nextInt();

            if (sudoku.makeMove(row, col, num)) {
                System.out.println("Jogada realizada com sucesso!");
            } else {
                System.out.println("Jogada inválida. Tente novamente.");
            }
        }

        sudoku.printBoard();
        System.out.println("Parabéns! Você resolveu o Sudoku!");
        scanner.close();
    }
}
