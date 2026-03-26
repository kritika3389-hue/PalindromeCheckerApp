import java.util.*;

class PlagiarismDetector {
    HashMap<String, Set<String>> index = new HashMap<>();

    List<String> getNgrams(String text, int n) {
        String[] words = text.split(" ");
        List<String> grams = new ArrayList<>();
        for (int i = 0; i <= words.length - n; i++) {
            grams.add(String.join(" ", Arrays.copyOfRange(words, i, i + n)));
        }
        return grams;
    }

    void addDocument(String id, String text) {
        for (String g : getNgrams(text, 5)) {
            index.putIfAbsent(g, new HashSet<>());
            index.get(g).add(id);
        }
    }
}