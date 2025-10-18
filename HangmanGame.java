import java.util.Scanner;
public class HangmanGame {
    private String word;
    private char[] hiddenWord;
    private int attemptsLeft;

    public HangmanGame (String word){
        this.word=word;
        this.hiddenWord=new char[word.length()];
        this.attemptsLeft=6; 

        for(int i=0;i<hiddenWord.length;i++){
            hiddenWord[i]='_';
        }
    }

    public boolean guessLetter(char letter){
        boolean correctGuess=false;
        letter=Character.toUpperCase(letter);
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)==letter){
                hiddenWord[i]=letter;
                correctGuess = true;
            }
        }
        if(!correctGuess){
            attemptsLeft--;
        }
        return correctGuess;
    }

    public boolean guessWord(String guess){
        guess=guess.toUpperCase();
        if(guess.equals(word)){
            hiddenWord=word.toCharArray();
            return true;
        }else{
            attemptsLeft--;
            return false;
        }
    }
    
    public boolean isWordGussed(){
        return word.equals(new String(hiddenWord));
    }
    
    public boolean isGameOver(){
        return attemptsLeft<=0 || isWordGussed();
    }

    public String getHiddenWord(){
        return new String(hiddenWord);
    }

    public int getAttemptsLeft(){
        return attemptsLeft;
    }

    public String getWord(){
        return word;
    }

    public void startGame(){
        Scanner scanner = new Scanner(System.in);

        String wordToGuess = WordList.getRandomWord();
                HangmanGame hangmanGame = new HangmanGame(wordToGuess);
                System.out.println("Great! Let's start the Hangman game.");
        
                while(!hangmanGame.isGameOver()){
                    System.out.println("Word to guess: " + hangmanGame.getHiddenWord());
                    System.out.println("Attempts left: " + hangmanGame.getAttemptsLeft());
                    System.out.print("Enter your guess (letter or word): ");
        
                   
                    String guess = scanner.nextLine().trim().toUpperCase();
        
                    if(guess.length() == 1){
                        char letter = guess.charAt(0);
                        if(hangmanGame.guessLetter(letter)){
                            System.out.println("Good guess!");
                        }else{
                            System.out.println("Wrong guess!");
                        }
                    }else{
                        if(hangmanGame.guessWord(guess)){
                            System.out.println("Congratulations! You've guessed the word!");
                        }else{
                            System.out.println("Wrong guess!");
                        }
        }  }

        scanner.close();
    }




    
}
