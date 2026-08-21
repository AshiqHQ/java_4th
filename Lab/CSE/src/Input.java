import java.util.Scanner;

public class Input {
    public static void main(String[] args){

        int a,b;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 1st value: ");
        a = sc.nextInt();
        System.out.println("Enter 2nd value: ");
        b = sc.nextInt();

        System.out.println("Value: "+a +" " +b);

        System.out.println("Sum: "+(a+b));
        System.out.println("Sub: "+(a-b));
        System.out.println("Multi: "+(a*b));
        System.out.println("Div: "+(a/b));
        System.out.println("Rem: "+(a%b));

        sc.close();
    }
}
