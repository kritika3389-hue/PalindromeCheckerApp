import java.util.*;

class Autocomplete {
    HashMap<String, Integer> freq = new HashMap<>();

    void addQuery(String q) {
        freq.put(q, freq.getOrDefault(q, 0) + 1);
    }

    List<String> search(String prefix) {
        PriorityQueue<String> pq = new PriorityQueue<>(
            (a, b) -> freq.get(b) - freq.get(a)
        );

        for (String q : freq.keySet()) {
            if (q.startsWith(prefix)) pq.add(q);
        }

        List<String> res = new ArrayList<>();
        for (int i = 0; i < 10 && !pq.isEmpty(); i++) res.add(pq.poll());
        return res;
    }
}