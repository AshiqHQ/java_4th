public class Main {
    public static void main(String args[]){  
       Vote v = new Vote();

       try {
           v.validate(15);
       }
       catch (Exception e) {
           System.out.println(e.getMessage());
       }

       System.out.println("Rest of the code...");
   }
}
