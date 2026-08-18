//E,W,N,S EX:WNEENESENNN
public class shortestpath {
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        int x=0 , y=0;
        for (int i=0 ; i<path.length() ; i++){
            if (path.charAt(i)=='S'){
                y++;

            }
            else if (path.charAt(i)=='N'){
                y--;

            }

            else if (path.charAt(i)=='W'){
                x--;

            }
            else if (path.charAt(i)=='E'){
                x++;

            }

        }
        int x2= x*x;
        int y2 = y*y;
        double dist = Math.sqrt(x2+y2);
        System.out.println(dist);
    }
    
}
