public class traprainwater {
    public static int calcwater(int height[] , int width){
        int n = height.length;
        int[] leftMax = new int[height.length];
        leftMax[0] = height[0];
        for (int i=1; i<height.length; i++){
            leftMax[i] = Math.max(leftMax[i-1],height[i]);
        }
        int rightMax[] = new int[height.length];
        rightMax[n-1] = height[n-1];

        for (int i=n-2 ; i>=0 ; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        int trapwater=0;
        for (int i=0 ; i<n ; i++){
            int waterlevel = Math.min(leftMax[i],rightMax[i]);
            trapwater+=(waterlevel-height[i])*width;
        }
        return trapwater;
        
    }
    public static void main(String[] args){
        int[] height = {4,2,0,6,3,2,5};
        System.out.println(calcwater(height,1));
    }
    
}
