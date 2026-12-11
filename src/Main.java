import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        String[] words = {
                "кот", "собака", "попугай", "кот",
                "хомяк", "собака", "черепаха", "лиса",
                "волк", "попугай", "кот", "медведь",
                "лиса", "заяц", "собака", "тигр"
        };

        HashSet<String> checkedWords = new HashSet<>();

        System.out.println("уникальные слова:");
        for (String word : words) {
            if (!checkedWords.contains(word)) {
                int count = 0;
                for (String currentWord : words) {
                    if (word.equals(currentWord)) {
                        count++;
                    }
                }
                if (count == 1) {
                    System.out.println(word);
                }
                checkedWords.add(word);
            }
        }

        checkedWords.clear();

        System.out.println("\nповторяющиеся слова:");
        for (String word : words) {
            if (!checkedWords.contains(word)) {
                int count = 0;
                for (String currentWord : words) {
                    if (word.equals(currentWord)) {
                        count++;
                    }
                }
                if (count > 1) {
                    System.out.println(word + " — " + count + " раза");
                }
                checkedWords.add(word);
            }
        }
    }
}