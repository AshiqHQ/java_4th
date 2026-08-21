public class Phone_Main {
    public static void main(String[] args) {
        Phone p = new Phone("Samsung", 50000.00);
        System.out.println(p.getName());
        System.out.println(p.getPrice());
        System.out.println(p.toString());
    }
}
