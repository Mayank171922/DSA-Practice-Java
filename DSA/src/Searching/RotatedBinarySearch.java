package Searching;

public class RotatedBinarySearch {
    static void main() {
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;
        int ans = search(nums,target);

        System.out.println(ans);
    }

    public static int search(int[] nums, int target) {

        int pivot = findPivot(nums);

        if(pivot == -1){
            return pivotBinarySearch(nums,target,0,nums.length - 1);
        }

        if(nums[pivot] == target){
            return pivot;
        }

        if(target >= nums[0]){
            return pivotBinarySearch(nums,target,0,pivot - 1);
        }
         return pivotBinarySearch(nums,target,pivot + 1,nums.length - 1);
    }


    static int findPivot(int[] array){
        int start = 0;
        int end = array.length - 1;
        while(start<=end){
            int mid = start + (end - start) / 2;

            if(mid < end && array[mid]>array[mid + 1]){
                return mid;
            }
            if(mid > start && array[mid]<array[mid-1]){
                return mid  - 1;
            }
            if(array[start] > array[mid]){
                end = mid - 1;
            }
            else{
                start  = mid + 1;
            }
        }
        return  -1;
    }

    static int pivotBinarySearch(int[] arr,int tar,int start,int end){
        while(start<=end){
            int mid = start + (end - start) / 2;
            if(arr[mid]>tar){
                end = mid - 1;
            }
            else if(arr[mid]<tar){
                start = mid + 1;
            }
            else{
                return mid;
            }

        }
        return -1;
    }
}
