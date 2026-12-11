package Searching;

public class FindFloor {
    static void main() {
        int[] array = {1,2,3,5,6,8,9,15,20};
        int target = 8;
        int ans = findFloor(array,target);

        System.out.println(ans);
    }

    static int findFloor(int[] arr,int tar){

        if(tar==arr[arr.length-1]){
            return arr[0];
        }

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
        return arr[end];
    }
}
