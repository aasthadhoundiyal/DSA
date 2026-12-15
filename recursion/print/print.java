//n to 1

package recursion.print;

/**
 * print
 */
public class print {
    public static void n_to_1(int n){
         if (n==1){
            System.out.println(n);
            return;
         }
        System.out.println(n+ " ");
        n_to_1(n-1);
    } 

    public static void main(String[] args){
        n_to_1(10);
    }

}