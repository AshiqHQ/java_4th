public class Main{                      //02
    public static void main(String[] args){

        System.out.println("For Bird");
        Bird b = new Bird();
        b.canFly();
        b.canRun();
        b.canSwim();

        System.out.println("\nFor Fish");
        Fish f = new Fish();
        f.canFly();
        f.canRun();
        f.canSwim();

        System.out.println("\nFor Cat");
        Cat c = new Cat();
        c.canFly();
        c.canRun();
        c.canSwim();
    }
}
