package Arrays.arrays;

import java.util.Arrays;

public class FirstAndLastIndex {
    static void main(String[] args) {
        int[] array = {5,7,7,7,7,8,8,10};
        int target = 9;

        int[] ans = searchRange(array,target);

        System.out.println(Arrays.toString(ans));
    }

    static int[] searchRange(int[] nums,int target){
        int[] ans = {-1,-1};

        int start = searchAgain(nums,target,true);
        int end = searchAgain(nums,target,false);

        ans[0] = start;
        ans[1] = end;

        return ans;
    }

    static int searchAgain(int[] nums,int target,boolean findStartIndex){
        int ans = -1;

        int start = 0;
        int end = nums.length - 1;
        while(start<=end){
            int mid = start + (end - start) / 2;

            if(nums[mid]<target){
                start = mid + 1;
            }
            else if(nums[mid]>target){
                end = mid - 1;
            }
            else{
                ans = mid;
                if(findStartIndex){
                    end = mid - 1;
                }
                else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
