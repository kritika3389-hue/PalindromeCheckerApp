import java.util.*;

class MultiLevelCache {

    LinkedHashMap<String, String> L1 =
        new LinkedHashMap<>(10000, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry e) {
                return size() > 10000;
            }
        };

    HashMap<String, String> L2 = new HashMap<>();
    HashMap<String, String> L3 = new HashMap<>();

    String getVideo(String id) {

        if (L1.containsKey(id)) return L1.get(id);

        if (L2.containsKey(id)) {
            L1.put(id, L2.get(id));
            return L2.get(id);
        }

        if (L3.containsKey(id)) {
            L2.put(id, L3.get(id));
            return L3.get(id);
        }

        return null;
    }
}