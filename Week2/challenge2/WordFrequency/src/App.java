import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap<String, Integer> wordCounter = new HashMap<String, Integer>();

        String phraseInput = IO.readln("Give me a phrase to count words: ");
        
        if(phraseInput.isEmpty() || phraseInput.isEmpty()) {
            IO.println("Invalid input, write something");
            return;
        }

        String caseSensitive = IO.readln("Do you want it to be case sensitive?: (y/n) ");
        if(!caseSensitive.equals("y") && !caseSensitive.equals("n")) {
            IO.println("Invalid input, write y or n");
            return;
        }

        if(caseSensitive.equals("n")) {
            phraseInput = phraseInput.toLowerCase();
        }

        for(String word : phraseInput.split(" ")) {
            if (wordCounter.containsKey(word)) {
                wordCounter.put(word, wordCounter.get(word) + 1);
            } else {
                wordCounter.put(word, 1);
            }
        }

        for (String key : wordCounter.keySet()) {
            IO.println(key + ": " + wordCounter.get(key));
        }

    }
}
