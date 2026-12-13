package Arrays.arrays;

public class FindPeakElementIndex {
    static void main() {
        int[] array = {0,1,5,20,1,0};

        int ans = peakIndexInMountainArray(array);
        System.out.println(ans);

    }

    public static int peakIndexInMountainArray(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        while(start<end){
            int mid = start + (end - start) / 2;

            if(nums[mid]>nums[mid+1]){
                end = mid; // END = MID because mid can be a potential answer
            }
            else{
                start = mid + 1;// START = MID + 1 because if arr[mid] > arr[mid + 1] why would we choose smaller element
            }
        }
        return start;//returning start because when loop ends, start and end will point to same answer
    }
}
