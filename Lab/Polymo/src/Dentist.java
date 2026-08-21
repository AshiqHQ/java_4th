public class Dentist extends Doctor{
    private int id;

    public void setId(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }

    public String toString(){
        return ("Dentist[ Id: "+ id +" ]");
    }

}
