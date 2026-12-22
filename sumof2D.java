public class sumof2D {
    public static void main(String args[]){
        int[][] arr = {{10,20,30},
                    {40,50,60},
                    {70,80,90}};
        int sum = 0;
        for(int i =0;i<arr.length;i++){
            for(int j = 0; j<arr.length;j++){
                sum += arr[i][j];
            }
        }
         System.out.println("the sum:"+sum);
    }
}
