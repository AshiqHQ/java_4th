public class Circle {
    private double radius = 1.0;
    private String colour = "Black";

    public Circle(){ }

    public Circle(double radius, String colour){
        this.radius = radius;
        this.colour = colour;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }
    public void setColour(String colour){
        this.colour = colour;
    }
    public double getRadius(){
        return radius;
    }
    public String getColour(){
        return colour;
    }
}

