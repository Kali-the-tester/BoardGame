import java.util.Random;

public class WordList{
    private static final String[] WORDS = {
        "JAVA", "PYTHON", "COMPUTER", "PROGRAM", "HANGMAN", "CODE", "KALKIDAN"

    };

    public static String getRandomWord(){
        Random random = new Random();
        return WORDS[random.nextInt(WORDS.length)];
    }

}
    

