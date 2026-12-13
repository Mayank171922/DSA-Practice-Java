package Arrays;

public class FindPeakElement {

    static void main() {
        int[] array = {1,2,1,3,5,6,4};

        int result = findPeakElement(array);

        System.out.println(result);
    }

    public static int findPeakElement(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        while(start<end){
            int mid = start + (end - start) / 2;

            if(nums[mid]>nums[mid+1]){
                end = mid;
            }
            else{
                start = mid + 1;
            }
        }
        return start;
    }
}
