import java.util.*;
class all{
    public static int[] bubble(int[] arr){               //BUBBLE SORT
        for(int turn=0 ; turn<arr.length-1 ; turn++){
            for (int j=0 ; j<arr.length-1-turn ; j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    public static int[] selection(int[] arr){
        for (int i=0 ; i<arr.length-1 ; i++){
            int minPos = i;
            for (int j=i+1 ; j<arr.length;j++){
                if (arr[minPos]>arr[j]){
                    minPos=j;

                }
                
            }
        
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i]=temp;
       }
       return arr;

    }

    public static int[] insertion(int[] arr){
        for (int i = 1 ; i<arr.length ; i++){
            int curr = arr[i];
            int prev = i-1;
            while (prev>=0 && arr[prev]>curr) {
                arr[prev+1]=arr[prev];
                prev--;
                
            }
            arr[prev+1]=curr;
        }
        return arr;
    }

    public static int[] counting(int[] arr){
        int largest = Integer.MIN_VALUE;
        for(int i =0 ; i<arr.length ; i++){
            largest = Math.max(largest,arr[i]);
        }

        int[] count = new int[largest+1];
        for(int i=0 ; i<arr.length ; i++){
            count[arr[i]]++;
        }

        int j = 0 ;
        for (int i=0 ; i<count.length ; i++){
            while (count[i]>0) {
                arr[j]=i;
                j++;
                count[i]--;
                
            }
        }
        return arr;
    }


    public static void main(String[] args){
    int[] arr = {5,4,1,3,2};
    System.out.println(Arrays.toString(counting(arr)));
    }
}

