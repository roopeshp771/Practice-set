public class Additiontwomatrix {
    public static void main(String args[]){
        int[][] a = {{1,2},
                    {3,4}};
        int[][] b ={{2,4},
                    {5,6}};
        int[][] c = new int[2][2];
        for(int i = 0; i<a.length;i++){
            for(int j =0;j<a[0].length;j++){
                c[i][j] = a[i][j]+b[i][j];
            }
        }
        for(int i =0 ;i<a.length;i++){
        for(int k = 0;k<a.length;k++){
            System.out.print(c[i][k]+" ");
        }
        System.out.println();
    }
}
}
