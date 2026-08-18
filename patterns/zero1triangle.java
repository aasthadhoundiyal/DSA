

public class zero1triangle {
    public static void hi(){
         int no = 1;
         for (int i=1 ; i<6 ; i++){
            for (int j=1 ; j<=i ; j++){
                System.out.print(no);
                if (no==1){
                    no=0;
                }
                else{
                    no=1;
                }
            }
            System.out.println();
         }
    }
    public static void main(String[] args){
        hi();
    }
    
}
