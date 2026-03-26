import java.util.*;

class DNSEntry {
    String ip;
    long expiry;

    DNSEntry(String ip, int ttl) {
        this.ip = ip;
        this.expiry = System.currentTimeMillis() + ttl * 1000;
    }
}

class DNSCache {
    HashMap<String, DNSEntry> cache = new HashMap<>();

    String resolve(String domain) {
        DNSEntry e = cache.get(domain);
        if (e != null && System.currentTimeMillis() < e.expiry) {
            return e.ip;
        }
        String ip = "172.217.14." + new Random().nextInt(255);
        cache.put(domain, new DNSEntry(ip, 300));
        return ip;
    }
}