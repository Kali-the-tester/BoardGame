import java.util.Scanner;

public class BoardGames {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean ValidInput = false;
        int choice = 0;
         System.out.println(" Welcome to the Boardgames! \nEnter your name: ");
         String playerName = scanner.nextLine();
         System.out.println("Hello " + playerName +"!" );
        
        do {
            System.out.println("What would you like to play?.\n1. Hangman\n2. Memory Game\n3. Four in row \n4. Exit: ");
        
            if (scanner.hasNextInt()){
                choice = scanner.nextInt();
                scanner.nextLine();
                ValidInput = true;
            } 
            

        switch(choice) {
            case 1:
            System.out.println("Lets play Hangman! ");
            String wordToGuess = WordList.getRandomWord();
            HangmanGame hangmanGame = new HangmanGame(wordToGuess);
            hangmanGame.startGame();

            break;
                
            case 2:
            System.out.println("Starting Memory game! 0-3 \n");
            MemoryGame memoryGame = new MemoryGame();
            memoryGame.startGame();
            
            break;
            case 3:
            Connect3Game connectFourGame = new Connect3Game();
            System.out.println("Starting Connect Four game...");
            connectFourGame.startGame();

            break;

            case 4:
                System.out.println("Maybe next time! Goodbye.");
                scanner.close();
                return;
            

            default:
                System.out.println("Invalid choice. Please select a valid option between 1-4.");
                ValidInput = false;
                continue;
                
            }

        } while (!ValidInput);
        scanner.close();

    }


}
    
    
