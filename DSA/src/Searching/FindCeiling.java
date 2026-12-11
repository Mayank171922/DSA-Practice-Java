package Searching;

public class FindCeiling {
    static void main() {

        int[] arr = {2,3,5,9,14,16,18};
        int target = 15;

        System.out.println(binarySearch(arr,target));

    }

    static int binarySearch(int[] array,int target){
        int start = 0;
        int end = array.length-1;

        while(start<=end){

            int mid = start + (end -start)/2;

            if(array[mid]<target){
                start = mid + 1;
            }
            else if (array[mid]>target) {

                end = mid - 1;
            }
            else {
                return array[mid];
            }
        }
        return array[start];
    }
}
