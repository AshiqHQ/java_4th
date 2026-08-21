public class Laptop_Main {
    public static void main(String[] args) {
        Laptop l = new Laptop("Dell", 60000.00);
        System.out.println(l.getName());
        System.out.println(l.getPrice());
        System.out.println(l.toString());
    }
}
