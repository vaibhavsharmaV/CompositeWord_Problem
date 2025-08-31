import java.nio.file.*;
import java.util.*;

public class WordComposition {
    static Map<String, Boolean> memoCache = new HashMap<>();

    public static void main(String[] args) throws Exception {
        String fileName;

        if (args.length == 0) {
            fileName = "Input_02.txt";
            System.out.println("No input file provided. Defaulting to " + fileName);
        } else {
            fileName = args[0];
        }

        List<String> words = Files.readAllLines(Paths.get(fileName));
        Set<String> dictionary = new HashSet<>(words);

        long start = System.currentTimeMillis();

        words.sort((a, b) -> b.length() - a.length());

        String firstLongest = "";
        String secondLongest = "";

        for (String word : words) {
            dictionary.remove(word);
            if (canForm(word, dictionary)) {
                if (firstLongest.isEmpty()) {
                    firstLongest = word;
                } else {
                    secondLongest = word;
                    break;
                }
            }
            dictionary.add(word);
        }

        long end = System.currentTimeMillis();

        System.out.println("LongestCompound Word: " + firstLongest);
        System.out.println("SecondLongest Word: " + secondLongest);
        System.out.println("Time Taken: " + (end - start) + " ms");
    }

    static boolean canForm(String word, Set<String> dictionary) {
        if (memoCache.containsKey(word)) return memoCache.get(word);

        for (int i = 1; i < word.length(); i++) {
            String prefix = word.substring(0, i);
            String suffix = word.substring(i);

            if (dictionary.contains(prefix)) {
                if (dictionary.contains(suffix) || canForm(suffix, dictionary)) {
                    memoCache.put(word, true);
                    return true;
                }
            }
        }

        memoCache.put(word, false);
        return false;
    }
}
