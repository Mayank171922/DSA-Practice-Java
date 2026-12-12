package Arrays.arrays;

public class FindElementInInfiniteArray {
    static void main() {

        int[] array = {1,3,5,7,9,12,14,25,36,47,53,65,68,72,89,99,100};
        int target = 47;

        System.out.println(ans(array,target));

    }
   //USING THIS METHOD WE FIND START AND END RANGE WHERE OUR TARGET IS BECAUSE IN INFINITE ARRAY WE CANNOT DETERMINE END
   //SO WE START WITH SMALLEST BOX AND INCREASE IT TWICE EVERYTIME UNTIL THE TARGET IS LESS THAN NUMS[END]
    static int ans(int[] nums,int target){
        int start = 0;
        int end = 1;

        while(target>nums[end]){
            int temp = end + 1;
            //double the box size
            //end = previous end + size of box * 2
            end = end + ((end - start + 1) * 2);
            start = temp;
        }
        return binarySerach(nums,target,start,end);
    }
    static int binarySerach(int[] nums,int target,int start,int end){
        while(start<=end){
            int mid = start + (end - start) / 2;

            if(nums[mid]<target){
                start = mid + 1;
            }
            else if(nums[mid]>target){
                end = mid - 1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
