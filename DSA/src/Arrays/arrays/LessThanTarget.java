package Arrays.arrays;

public class LessThanTarget {
    static void main() {
        int[] arr1 = {-1,1,2,3,1};
        int tar1 = 2;
        int[] arr2 = {-6,2,5,-2,-7,-1,3};
        int tar2 = -2;

        int res1 = countPairs(arr1,tar1);
        int res2 = countPairs(arr2,tar2);

        System.out.println("Pairs whose sum is less than target: "+res1);
        System.out.println("Pairs whose sum is less than target: "+res2);
    }

    static int countPairs(int[] arr,int target){
        int count = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if(arr[i] + arr[j] < target){
                    count++;
                }

            }
        }
        return count;
    }
}
