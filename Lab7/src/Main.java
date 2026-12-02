import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String text = "cat dog pasta october rust peter steele type o negative";

        String[] words = text.split(" ");

        String[] result = Arrays.stream(words)
                .filter(word -> {
                    for (int j = 0; j < word.length(); j++) {
                        for (int k = j + 1; k < word.length(); k++) {
                            if (word.charAt(j) == word.charAt(k)) {
                                return false;
                            }
                        }
                    }
                    return true;
                })
                .toArray(size -> new String[size]);

        System.out.println(Arrays.toString(result));
    }
}