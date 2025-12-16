package limiter;

import tp.ratelimitertype;
import models.ratelimitconfig;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class SlidingWindowLogRateLimiter extends ratelimiter {

    private final Map<String, Queue<Long>> logs = new ConcurrentHashMap<>();

    public SlidingWindowLogRateLimiter(ratelimitconfig config) {
        super(config, ratelimitertype.SLIDING_WINDOW_LOG);
    }

    @Override
    public synchronized boolean allowRequest(String userId) {
        long now = System.currentTimeMillis() / 1000;
        Queue<Long> q = logs.computeIfAbsent(userId, k -> new ArrayDeque<>());

        while (!q.isEmpty() && now - q.peek() >= config.getWindowinseconds()) {
            q.poll();
        }

        if (q.size() < config.getMaxrequests()) {
            q.add(now);
            return true;
        }
        return false;
    }
}
