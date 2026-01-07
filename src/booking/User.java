package booking;

public class User extends Person {

    private String email;

    public User(int id, String name, String email) {
        super(id, name);
        this.email = email;
    }

    @Override
    public String getRole() {
        return "User";
    }

    public String getEmail() {
        return email;
    }
}
