import java.util.Scanner;

public class DivZero {
    public static void main(String[] arge) {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Enter an integer value:");
        int n = s.nextInt();

        try {
            System.out.println(n / 0);
        }
        catch (ArithmeticException e) {
            System.out.println("Something wrong!" + e);
        }
        
        System.out.println("Check your code again...");
        s.close();
    } 
    
}
