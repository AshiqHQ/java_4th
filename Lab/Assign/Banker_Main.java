public class Banker_Main {
    public static void main(String[] args) {
        Banker b1 = new Banker();
        System.out.println(b1.getId());
        System.out.println(b1.getName());
        System.out.println(b1.toString());

        Banker b2 = new Banker();
        b2.setId(4450520);
        b2.setName("Ibrahim");
        System.out.println(b2.getId());
        System.out.println(b2.getName());
        System.out.println(b2.toString());

    }
}
