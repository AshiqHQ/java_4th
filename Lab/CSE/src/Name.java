import java.util.Scanner;

public class Name {
    public static void main(String[]agrs)
    {
      String name,sec;
      int id,sem;
      
      System.out.println("Enter values : ");
      Scanner s = new Scanner(System.in);

      name= s.nextLine();
      id= s.nextInt();
      sem= s.nextInt();

      s.nextLine();
      sec= s.nextLine();

      System.out.println("Name: "+name+"\nID: "+id+"\nSemester: "+sem+"th"+"\nSection: "+sec);

      s.close();
  }
  
}