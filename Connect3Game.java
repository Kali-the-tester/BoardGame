import java.util.Objects;
import java.util.Scanner;


public class Connect3Game {
    private int winningPlayer = 0;
    private int playerTurn = 1; 
    private boolean draw = false;
    private final int ROWS = 6;  
    private final int COLUMNS = 7;
    private String[][] board;  
    private char currentPlayer; 
    

    public Connect3Game( ) {  
        winningPlayer = 0;
        playerTurn = 1;
        draw = false;
        board = new String[6][7]; 

    }  

    private void newBoard() {  
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                board[i][j] = " -"; 
            }
        }
        currentPlayer = 'Y';
    }

      public void displayBoard() {
        System.out.println(" ** Connect 4 Board ** ");

        for (int i = 0; i < 6; i++){
            for (int j = 0; j < 7; j++){
                System.out.print(board[i][j]);
            }
            System.out.println();

            System.out.println("+");
            for (int j = 0; j < 7; j++){
            System.out.println(" " );
           } 
           System.out.println();
        }   
      
        System.out.println("");
        for (int column = 0; column < COLUMNS; column++) {
            System.out.print(" " + column + "  ");
        }
        System.out.println("\n");
    }

    private boolean ValidInput(String input) {
        return ((Objects.equals(input, "0")) || 
                (Objects.equals(input, "1")) || 
                (Objects.equals(input, "2")) || 
                (Objects.equals(input, "3")) || 
                (Objects.equals(input, "4")) || 
                (Objects.equals(input, "5")) || 
                (Objects.equals(input, "6")) ||
                (Objects.equals(input, "7")));
    }

    private boolean isColumnFull(int column) {
        return (board[0][column].equals(" X ") || board[0][column].equals(" O "));
        
    }
    private boolean placeDiskInColum(int column) {
        if (column < 0 || column >= COLUMNS || isColumnFull(column)) {
            return false; 
        }

        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][column].equals(" -")) {
                board[row][column] = (currentPlayer == 'Y') ? " Y " : " R ";
                return true; 
            }
        }
        return false; 
    }
    

   

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        newBoard();
        while (true) {
            System.out.println("Current board:");
            displayBoard();
            System.out.println("Player " + currentPlayer + ", enter your column (0-" + (COLUMNS - 1) + "): ");
            int COLUMNS = 0;
            try {
            
                COLUMNS = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 0 and " + (COLUMNS - 1) + ".");
                continue;
            }
            if (!placeDiskInColum(COLUMNS)) {
                System.out.println("Column full or invalid. Try again.");
                continue;
            }
            if (checkWin()) {
                System.out.println("Player " + currentPlayer + " wins!");
                displayBoard();
                break;
            } 
            currentPlayer = (currentPlayer == 'Y') ? 'R' : 'Y'; 
        }
        scanner.close();

        
    

    

    } 
    
    

    
    
}
