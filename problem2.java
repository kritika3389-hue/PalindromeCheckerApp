package PalindromeCheckerApp;
import java.util.*;

class InventoryManager {
    HashMap<String, Integer> stock = new HashMap<>();
    HashMap<String, Queue<Integer>> waiting = new HashMap<>();

    synchronized String purchaseItem(String productId, int userId) {
        int s = stock.getOrDefault(productId, 0);
        if (s > 0) {
            stock.put(productId, s - 1);
            return "Success";
        }
        waiting.putIfAbsent(productId, new LinkedList<>());
        waiting.get(productId).add(userId);
        return "Added to waiting list";
    }

    int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }
}