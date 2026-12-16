package Arrays.arrays2D;

import java.util.Arrays;

public class BinarySearchIn2DArray {

    static void main(String[] args) {
        int[][] array = {{1,3,7,9},
                         {15,23,45,68},
                         {8,102,118,126}
                         };
        int target =  118;

        int[] ans = binarySearch(array,target);

        System.out.println(Arrays.toString(ans));
    }

    public static  int[] binarySearch(int[][] array,int target){

        for (int i = 0; i < array.length; i++) {
            int start = 0;
            int end = array[i].length - 1;

            while(start <= end){
                int  mid = start + (end - start) / 2;

                if(array[i][mid] < target){
                    start = mid + 1;
                }
                else if(array[i][mid] > target){
                    end = mid - 1;
                }
                else{
                    return new int[]{i,mid};
                }
            }

        }
        return new int[]{-1,-1};
    }


}
