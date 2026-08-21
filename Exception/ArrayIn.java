public class ArrayIn {
    public static void main(String[] args){
        int[] n = new int[4];

        n[0] = 2;
        n[1] = 5;
        n[2] = 8;
        n[3] = 4;

        try {
            System.out.println(n[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Something wrong!" + e);
        }
        catch (Exception e) {
            System.out.println("Something wrong!..." + e);
        }
        finally{
            System.out.println("Finally found.");
        }

        System.out.println("Check your code again...");
    }
}
