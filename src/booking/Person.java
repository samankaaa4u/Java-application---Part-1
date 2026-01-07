package booking;

public abstract class Person {

    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Abstract method (for polymorphism)
    public abstract String getRole();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
