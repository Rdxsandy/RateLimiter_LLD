package models;

public class ratelimitconfig {

    private final int maxrequests;
    private final int windowinseconds;

    public ratelimitconfig(int maxrequests, int windowinseconds) {
        this.maxrequests = maxrequests;
        this.windowinseconds = windowinseconds;
    }

    public int getMaxrequests() {
        return maxrequests;
    }

    public int getWindowinseconds() {
        return windowinseconds;
    }
}
