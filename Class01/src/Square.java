public class Square {
    private double length;
    private String colour;

    public Square(){
        length = 5.0;
        colour = "Red";
    }
    public void setLength(double length){
        this.length = length;
    }
    public void setColour(String colour){
        this.colour = colour;
    }
    public double getLength(){
        return length;
    }
    public String getColour(){
        return colour;
    }
}
