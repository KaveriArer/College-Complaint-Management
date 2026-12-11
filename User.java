public abstract class User {

    private String name;
    private String userId;
    private String password;

    public User(String name, String userId, String password) {
        this.name = name;
        this.userId = userId;
        this.password = password;
    }

    // Encapsulation: Getters
    public String getName() {
        return name;
    }

    public String getUserId() {
        return userId;
    }

    public String getPassword() {
        return password;
    }

    // Abstraction
    public abstract void displayRole();

    public boolean login(String id, String pass) {
        return userId.equals(id) && password.equals(pass);
    }
}