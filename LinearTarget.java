public class LinearTarget{
    public static int search(int[] collection,int val){
        for(int i = 0; i < collection.length;i++){
            if(collection[i] == val){
                return i;
            }
        }
         return -1;
    }
    public static void main(String[] args){
        int[] arr = {10,20,30,40,50};
        int target = search(arr,30);
        System.out.println(target);
    }
}