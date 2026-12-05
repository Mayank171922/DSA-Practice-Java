package Searching;

public class OrderAgnostics {
    static void main(String[] args) {

        int[] arr = {1,5,9,15,24,36,45,68,75,96,99};
        int[] arr1 = {100,89,75,56,45,37,28,15,12,7,4,3,1};
        int target1 = 15;
        int target = 45;

        int ans = binarySearch(arr,target);
        System.out.println(ans);

        int ans1 = binarySearch(arr1,target1);
        System.out.println(ans1);

    }
    public static int binarySearch(int[] array,int target){
        int start = 0;
        int end = array.length - 1;

        boolean isAsc = array[start] < array[end];

        while(start<=end){
            int mid = start + (end - start)/2;

            if(array[mid]==target){
                return mid;
            }

            if(isAsc){
                if(array[mid]<target){
                    start = mid +1;
                }
                else{
                    end = mid - 1;
                }
            }
            else{
                if(array[mid]>target){
                    start = mid  + 1;
                }
                else{
                    end = mid - 1;
                }
            }
        }

        return -1;
    }
}
