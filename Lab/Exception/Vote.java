public class Vote {
    public void validate(int age) {  

        if(age<18) {  
            throw new ArithmeticException("Person is not eligible to vote.");    
        }

        else {  
            System.out.println("Person is eligible to vote!!");  
        }  
}
}
