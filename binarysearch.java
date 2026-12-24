public class binarysearch {
    public static void main(String args[]){
        int[] arr = {10,20,30,40,50,60};
        int key = 50;
        int low = 0;
        int high = arr.length-1;
        while(low <= high){
            int mid = (low+high)/2;
            if(key == arr[mid]){
                System.out.println("the element is found at index:"+mid);
                return;
            }else if(key<arr[mid]){
                high = mid-1;
            }else{
                low = mid + 1;
            }
        }
        System.out.println("-1");
    }
}
