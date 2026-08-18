

import java.util.Arrays;

public class reverse {
    public static int[] reverseArray(int[] arr){
        int first=0;
        int last = arr.length-1;
        
        while(first<last){
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        } 
        return arr;
        

    }
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10};
        System.out.println(Arrays.toString(reverseArray(arr)));
    }
}
