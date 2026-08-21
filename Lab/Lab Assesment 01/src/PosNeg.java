import java.util.Scanner;

public class PosNeg {
    public static void main(String[] args){

        int b;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an integer: ");
        b = sc.nextInt();

        if(b>=1){
            System.out.println("Positive.");
        }
        else if(b==0){
            System.out.println("Zero.");
        }
        else{
            System.out.println("Negative.");
        }
        sc.close();

    }
}
