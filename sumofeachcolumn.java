public class sumofeachcolumn {
    public static void main(String[] args){
        int[][] arr = {{10,20,30},
                    {40,50,60},
                    {70,80,90}};
                int num = 0;
        for(int j = 0; j<arr[0].length;j++){
            int sum = 0;
            for(int i = 0; i<arr.length;i++){
                sum += arr[i][j];
                num += arr[i][j];
            }
            System.out.println("sum of column:"+sum);
        }
        System.out.println("sum of 2D:"+num);
    }
}
