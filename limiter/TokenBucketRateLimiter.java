package limiter;

import tp.ratelimitertype;
import models.ratelimitconfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketRateLimiter extends ratelimiter {

    private final Map<String, Integer> tokens = new ConcurrentHashMap<>();
    private final Map<String, Long> lastRefill = new ConcurrentHashMap<>();

    public TokenBucketRateLimiter(ratelimitconfig config) {
        super(config, ratelimitertype.TOKEN_BUCKET);
    }

    @Override
    public synchronized boolean allowRequest(String userId) {
        refill(userId);

        int available = tokens.getOrDefault(userId, config.getMaxrequests());
        if (available > 0) {
            tokens.put(userId, available - 1);
            return true;
        }
        return false;
    }

    private void refill(String userId) {
        long now = System.currentTimeMillis();
        long last = lastRefill.getOrDefault(userId, now);
        long elapsed = (now - last) / 1000;

        int refill = (int) ((elapsed * config.getMaxrequests())
                / config.getWindowinseconds());

        if (refill > 0) {
            int current = tokens.getOrDefault(userId, config.getMaxrequests());
            tokens.put(userId,
                    Math.min(config.getMaxrequests(), current + refill));
            lastRefill.put(userId, now);
        }
    }
}
