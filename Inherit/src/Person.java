public class Person {
    private int id;
    private String name;

    public Person() {
        id = 0;
        name = "Unknown";
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String toString() {
        return ("[ID: " + id + ", Name: " + name + "]");
    }
}
