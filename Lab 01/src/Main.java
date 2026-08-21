public class Main {
    public static void main(String[] args) {
        JFrame jf1 = new JFrame();
        System.out.println(jf1.toString());

        JFrame jf2 = new JFrame("Asus");
        System.out.println(jf2.toString());

        JFrame jf3 = new JFrame();
        jf3.setTitle("Samsung");
        jf3.setSize(150, 80);
        jf3.setVisible(true);
        System.out.println(jf3.toString());


    }
}
