package Searching;

public class FindFloor {
    static void main() {
        int[] array = {2,3,5,6,8,9,15,20};
        int target = 10;
        int ans = findFloor(array,target);

        System.out.println(ans);
    }

    static int findFloor(int[] arr,int tar){


        int start = 0;
        int end = arr.length - 1;

        while(start<=end){
            int mid = start + (end - start) / 2;

            if(arr[mid]<tar){
                start = mid + 1;
            }
            else if(arr[mid]>tar){
                end = end - 1;
            }
            else{
                return arr[mid];
            }
        }

        if (end < 0) {
            return arr[arr.length-1]; // No floor exists
        }

        return arr[end];
    }
}
