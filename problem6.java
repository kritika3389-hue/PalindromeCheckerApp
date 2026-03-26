import java.util.*;

class TokenBucket {
    int tokens;
    long lastRefill;
    int max = 1000;

    TokenBucket() {
        tokens = max;
        lastRefill = System.currentTimeMillis();
    }
}

class RateLimiter {
    HashMap<String, TokenBucket> clients = new HashMap<>();

    boolean check(String client) {
        clients.putIfAbsent(client, new TokenBucket());
        TokenBucket tb = clients.get(client);

        if (tb.tokens > 0) {
            tb.tokens--;
            return true;
        }
        return false;
    }
}