public class StrToInt {
    public static void main(String[] args) {
        String s = "54";

        try {
            int n = Integer.parseInt(s);
            System.out.println(n);
        }
        catch (Exception e) {
            System.out.println("Error!..." + e);
        }
    }
}
