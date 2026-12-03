package Arrays.arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DifferenceOfTwoArrays {
    static void main() {

        int[] nums1 = {1,2,3};
        int[] nums2 = {2,4,6};

        List<List<Integer>> ans  = findDifference(nums1,nums2);
        System.out.println(ans);
    }

    static List<List<Integer>> findDifference(int[] nums1,int[] nums2){

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for(int n : nums1){
            set1.add(n);
        }

        for(int n : nums2){
            set2.add(n);
        }

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        for(int n : set1){
            if(!set2.contains(n)){
                list1.add(n);
            }
        }

        for(int n : set2){
            if(!set1.contains(n)){
                list2.add(n);
            }
        }

        List<List<Integer>> list = new ArrayList<>();

        list.add(list1);
        list.add(list2);

        return list;

    }

}
