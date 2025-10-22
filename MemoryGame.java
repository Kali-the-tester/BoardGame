import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class MemoryGame {
    private static final int SIZE = 4;
    private static final char HIDDEN_SYMBOL = '*';
    private char[][] board = new char[SIZE] [SIZE];
    private boolean[][] revealed = new boolean[SIZE][SIZE];
   
    private static final char[] SYMBOLS = {
        'A', 'A', 'B', 'B',
        'C', 'C', 'D', 'D',
        'E', 'E', 'F', 'F',
        'G', 'G', 'H', 'H'
    };

    public MemoryGame(){
        shuffleBoard();
    }
    private void shuffleBoard(){
        List<Character> symbolsList = new ArrayList<>();
        for (char c : SYMBOLS){
            symbolsList.add(c);
        }

        Collections.shuffle(symbolsList);
        int index = 0;
        for (int i = 0; i < SIZE; i++){
            for (int j = 0; j < SIZE; j++){
                board[i][j] = symbolsList.get(index++);
            }
        }

    }


    private void displayBoard() {
        System.out.println("Current Board:" );
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (revealed[i][j]) {
                    System.out.print(board[i][j] + " ");
                } else {
                    System.out.print(HIDDEN_SYMBOL + " ");
                }
            }
            System.out.println();
        }
    } 

    public void startGame(){
        Scanner scanner = new Scanner(System.in);
        int matchesFound = 0;

        System.out.println("Welcome to Memory Game!" );
        System.out.println("Find all matching letter to win." );
        while (matchesFound < (SIZE * SIZE) / 2) {
            displayBoard();

            System.out.print("Enter row 0-3: ");
            int row1 = scanner.nextInt();
            System.out.print("Enter column 0-3: ");
            int col1 = scanner.nextInt();

            if(row1 < 0 || row1 >= SIZE || col1 < 0 || col1 >= SIZE || revealed[row1][col1]){
                System.out.println("Card already revealed. Try again");
                continue;

            }

            revealed[row1][col1] = true;
            displayBoard();

            System.out.print("Enter row 0-3: ");
            int row2 = scanner.nextInt();
            System.out.print("Enter column 0-3: ");
            int col2 = scanner.nextInt();
            revealed[row2][col2] = true;
            displayBoard();

            if (board[row1][col1] == board[row2][col2]) {
                System.out.println("Match found!");
                matchesFound++;
            } else {
                System.out.println("No match. Try again.");
                revealed[row1][col1] = false;
                revealed[row2][col2] = false;
            }
        }

        scanner.close();
        
    }
    
    
}
