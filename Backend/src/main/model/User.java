package model;

public class User {
    private long userId;
    private String name;
    public User(long userId, String name) {
        this.userId = userId;
        this.name = name;
    }
    public long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
