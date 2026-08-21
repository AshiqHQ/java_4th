public class Banker {
    private int id;
    private String name;

    public Banker() {
        id = 3224554;
        name = "Abdullah";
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
        return ("Banker [Id = " + id + ", Name = " + name + "]");
    }
}
