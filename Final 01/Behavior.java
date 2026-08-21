public abstract class Behavior {
    public void setFly(){
        System.out.println("Flying...");
    }

    public void setSwim(){
        System.out.println("Swiming...");
    }
    public void setRun(){
        System.out.println("Running...");
    }

    public abstract void canFly();
    public abstract void canRun();
    public abstract void canSwim();

}
