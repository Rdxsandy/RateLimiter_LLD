package factory;

import tp.*;
import limiter.*;
import models.ratelimitconfig;

public class ratelimiterfactory {

    public static ratelimiter createrateLimiter(
            ratelimitertype type,
            ratelimitconfig config) {
        switch (type) {
            case TOKEN_BUCKET:
                return new TokenBucketRateLimiter(config);
            case FIXED_WINDOW:
                return new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW_LOG:
                return new SlidingWindowLogRateLimiter(config);
            default:
                throw new IllegalArgumentException("Unsupported type: " + type);
        }
    }
}
