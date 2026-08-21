public class Triangle {
    private double base;
    private double height;

    public Triangle() {
        base = 10.0;
        height = 5.0;
    }
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double getBase() {
        return base;
    }
    public double getHeight() {
        return height;
    }
    public double getArea(){
        return(0.5*base*height);
    }
    public String toString(){
        return("Triangle[Base ="+base +", Height = "+height +"]");
    }
}
