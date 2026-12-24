public class ocurence {
    public static void main(String args[]){
        int[] arr = {10,20,10,30,10,40};
        int key = 10;
        int count = 0;
        for(int i = 0; i<arr.length;i++){
            if(arr[i] == key){
                System.out.println("found at index:"+i);
                count++;
            }
        }
        System.out.println("The ocurence of this key :"+count);
    }
}
