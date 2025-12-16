package limiter;

import tp.*;
import models.ratelimitconfig;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowRateLimiter extends ratelimiter {

    private final Map<String, Integer> counts = new ConcurrentHashMap<>();
    private final Map<String, Long> window = new ConcurrentHashMap<>();

    public FixedWindowRateLimiter(ratelimitconfig config) {
        super(config, ratelimitertype.FIXED_WINDOW);
    }

    @Override
    public synchronized boolean allowRequest(String userId) {
        long currentWindow = System.currentTimeMillis() / 1000 / config.getWindowinseconds();

        long lastWindow = window.getOrDefault(userId, currentWindow);
        if (lastWindow != currentWindow) {
            window.put(userId, currentWindow);
            counts.put(userId, 1);
            return true;
        }

        int count = counts.getOrDefault(userId, 0);
        if (count < config.getMaxrequests()) {
            counts.put(userId, count + 1);
            return true;
        }
        return false;
    }
}
