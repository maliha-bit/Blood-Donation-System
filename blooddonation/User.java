package blooddonation;

public class User {
    protected String name;
    protected String password;

    public User(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public boolean verifypass(String password) {
        return this.password.equals(password);
    }
}
