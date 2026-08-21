public class Main {
    public static void main(String[] args){

        //Run time polymorphism

        /*Birds e = new Eagle();
        e.egg();
        e.fly();

        Birds o = new Ostrich();
        o.egg();
        o.fly();*/
        
        
        Shape s = new Square();
        s.scale();
        s.draw();

        Shape t = new Triangle();
        t.scale();
        t.draw();
        
        
        
        //Compile time polymorphism

        /*Honda h = new Honda();
        h.start();
        h.speed();
        h.stop();

        Yamaha y = new Yamaha();
        y.start();
        y.speed();
        y.stop();*/
        
        
        /*Cat c = new Cat();
        c.sleep();
        c.sound();

        Dog d = new Dog();
        d.sleep();
        d.sound();*/
    }
}
