public class BreakCon {
    public static void main(String[] args){

        for(int i=0; i<5; i++){   // 0 1 3

            if(i==2){
                continue;
            }
            
            System.out.println("Number:"+i);

            if(i==3){
                break;
            }
        }

    }

}
