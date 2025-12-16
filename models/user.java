package models;

import tp.usertier; 

public class user {

    private final String userid;
    private final usertier usertier;

    public user(String userid, usertier usertier) {
        this.userid = userid;
        this.usertier = usertier;
    }

    public String getUserid() {
        return userid;
    }

    public usertier getUsertier() {
        return usertier;
    }
}
