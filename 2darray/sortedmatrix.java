public class sortedmatrix {
    public static boolean findElement(int[][] matrix , int key){
        int row = matrix.length-1 , col = 0;
        while (row>=0 && col<matrix[0].length){
            if (key==matrix[row][col]){
                System.out.println("index" + "(" + row + "," + col + ")");
                return true;
            }
            else if (key>matrix[row][col]){
                col++;

            }
            else if (key<matrix[row][col]){
                row--;
            }
        }
        System.out.println("not found");
        return false;
    }
    


    
}
