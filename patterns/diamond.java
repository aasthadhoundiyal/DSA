public class diamond{
    public static void hi(int n){
        int space = n-1;
        int star = 1;
        
        for (int i=1 ; i<=n ; i++){
            
            for (int j=1 ; j<=space ; j++){
                System.out.print("  ");


            }
            for (int j=1 ; j<=star; j++){
                System.out.print("* ");
            }
            System.out.println();
            space--;
            star+=2;
            
        }
        space=0;
        star = 2*n-1;

        for (int i=n ; i>0 ; i--){
            for (int j=1 ; j<=space ; j++){
                System.out.print("  ");


            }
            for (int j=1 ; j<=star; j++){
                System.out.print("* ");
            }
            System.out.println();
            space++;
            star-=2;

        }
    }
    public static void main(String[] args) {
        hi(4);
    }
}