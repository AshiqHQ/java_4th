public class Ten {
    public int a = 5;
    public static int b = 20;

    Ten(String s) {
        System.out.println(s);
    }

    Ten(int a, int b) {
        this("We are batch 30");
        a = a;
        Ten.b = b;
    }
}

