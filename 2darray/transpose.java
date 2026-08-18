public class transpose{
    public static void main(String[] args){
        int row=2,column=3;
        int[][] matrix= { {2,3,7}, {5,6,7} };
        int[][] tranpose = new int[column][row];
        for (int i=0 ; i<row ; i++){
            for (int j=0 ; j<column ; j++){
                tranpose[j][i]=matrix[i][j];
            }
        }

         for (int i=0 ; i<column ; i++){
            for (int j=0 ; j<row ; j++){
                System.out.print(tranpose[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}