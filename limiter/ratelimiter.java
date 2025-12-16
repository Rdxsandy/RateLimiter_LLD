package limiter;

import tp.ratelimitertype;
import models.ratelimitconfig;

public abstract class ratelimiter {

    protected final ratelimitconfig config;
    protected final ratelimitertype type;

    protected ratelimiter(ratelimitconfig config, ratelimitertype type) {
        this.config = config;
        this.type = type;
    }

    public abstract boolean allowRequest(String userId);
}
