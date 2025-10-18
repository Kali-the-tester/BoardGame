import java.util.Scanner;


public class ConnectFourGame {
    private final int ROWS = 3;  
    private final int COLUMNS = 3;
    private char[][] board;  
    private char currentPlayer; 

    public ConnectFourGame( ) {  
        board = new char[ROWS][COLUMNS];  
        currentPlayer = 'X'; 
        for (int i = 0; i < ROWS; i++) {  
            for (int j = 0; j < COLUMNS; j++) {  
                board[i][j] = ' ';  
            }  
            
        }  

    }  

    public boolean placeDiskInColum(int columns) {  
        if (columns < 0 || columns >= COLUMNS) {  
            return false;  
        }  
        for (int row = ROWS - 1; row >= 0; row--) {  
            if (board[row][columns] == ' ') {  
                board[row][columns] = currentPlayer;  
                return true;  
            }  
        }  
        return false;  
    }

    public boolean checkWin() {
        
        for (int r = 0; r < ROWS; r++) {  
            for (int c = 0; c < COLUMNS; c++) {  
                if (checkDirection(r, c, 1, 0) || 
                    checkDirection(r, c, 0, 1) || 
                    checkDirection(r, c, 1, 1) ||  
                    checkDirection(r, c, 1, -1)){
                    return true;  
                }  
            }  
        }  
        return false;   
    
      
    }
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {  
        char start = board[row][COLUMNS]; 
        if (start == ' ') return false;  
        for (int i = 1; i < 4; i++) {  
            int r = row + deltaRow * i;  
            int c = col + deltaCol * i;  
            if (r < 0 || r >= ROWS || c < 0 || c >= COLUMNS || board[r][c] != start) {  
                return false;  
            }  
        }  
        return true;  
    }

      public void displayBoard() {
        System.out.println();

        for (int row = 0; row < ROWS; row++){
            System.out.println("|");
            for (int col = 0; col < COLUMNS; col++){
                System.out.println(" " + board[row][col] + " |");
            }
            System.out.println();

            System.out.println("+");
            for (int col = 0; col < COLUMNS; col++){
            System.out.println("---+" );
           } 
           System.out.println();
        }   
      
        System.out.println("");
        for (int col = 0; col < COLUMNS; col++) {
            System.out.print(" " + col + "  ");
        }
        System.out.println("\n");
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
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
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X'; 
        }
        scanner.close();

        
    

    

    } 
    
    

    
    
}
