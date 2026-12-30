package uz.oop.tasks.model;

public abstract class Member {

    private static long counter = 0;

    private final long id;
    private String userName;
    private String password;
    private String fullName;

    public Member(String userName, String password, String fullName) {
        if(userName == null || userName.isBlank() || password == null || password.isBlank() ||
            fullName == null || fullName.isBlank()){
            throw new RuntimeException("Login, parol va ism bo'sh bo'lmasligi kerak");
        }

        this.id = ++counter;
        this.userName = userName;
        this.password = password;
        this.fullName = fullName.trim();
    }

    public long getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
