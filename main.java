import tp.usertier;
import models.user;
import service.ratelimiterservice;

public class main {

    public static void main(String[] args) {
        ratelimiterservice service = new ratelimiterservice();
        user u = new user("user1", usertier.FREE);

        for (int i = 1; i <= 15; i++) {
            System.out.println("Request " + i + " : " +
                    (service.allowRequest(u) ? "ALLOWED" : "BLOCKED"));
        }
    }
}
