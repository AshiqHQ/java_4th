public class Student extends Person {
    private int id;

    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public String toString(){
        return ("Student [Id = "+ id +"]");
    }
}
