import java.util.HashMap;

// цей клас повинен зберігати словник англійських і українських перекладів - dictionary
// він має вміти додавати пари слів до словника - addWord
// повинен приймати англійську фразу та повертати її український переклад - translate


// хешмап це колекція, яка зберігає ключ - значення
import java.util.HashMap;

public class Translator {
    private HashMap<String, String> dictionary = new HashMap<>();
    public void addWord(String english, String ukrainian) {
        english = english.toLowerCase();
        dictionary.put(english, ukrainian);
    }
    public String translate(String phrase) {
        String[] words = phrase.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toLowerCase();

            if (dictionary.containsKey(word)) {
                result.append(dictionary.get(word));
            } else {
                result.append(words[i]);
            }
            result.append(" ");
        }
        return result.toString().trim();
    }
}

