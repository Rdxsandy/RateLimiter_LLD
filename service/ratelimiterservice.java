package service;


import tp.ratelimitertype;
import tp.usertier;
import factory.ratelimiterfactory;
import limiter.ratelimiter;
import models.ratelimitconfig;
import models.user;

import java.util.HashMap;
import java.util.Map;

public class ratelimiterservice {

    private final Map<usertier, ratelimiter> limiters = new HashMap<>();

    public ratelimiterservice() {
        limiters.put(
                usertier.FREE,
                ratelimiterfactory.createrateLimiter(
                        ratelimitertype.TOKEN_BUCKET,
                        new ratelimitconfig(10, 60)));

        limiters.put(
                usertier.PREMIUM,
                ratelimiterfactory.createrateLimiter(
                        ratelimitertype.FIXED_WINDOW,
                        new ratelimitconfig(100, 60)));
    }

    public boolean allowRequest(user u) {
        return limiters.get(u.getUsertier())
                .allowRequest(u.getUserid());
    }
}
