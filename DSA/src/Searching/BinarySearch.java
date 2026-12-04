package Searching;

public class BinarySearch {

    static void main() {

        int[] arr = {-17,-15,-7,-3,-1,0,4,6,8,32,45,69,75};
        int target = 75;

        int ans = binarySearch(arr,target);

        System.out.println(ans);

    }

    public static int binarySearch(int[] array, int target){
        int start = 0;
        int end = array.length - 1;

        while(start <= end){
            int mid = start + (end - start)/2;

            if(array[mid] < target){
                start  = mid + 1;
            }
            else if(array[mid]>target){
                end = mid - 1;
            }
            else{
                return mid;
            }

        }
        return -1;
    }
}
