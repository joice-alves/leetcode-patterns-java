package com.jmaiara.leetcode.two_pointers.two_sum;

import java.util.HashMap;
import java.util.Map;

/**
 * Hello world!
 *
 */
public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            } else map.put(nums[i],i); 
        }
        
        return new int[]{};
     
    }

    public static void main( String[] args ) {
        
        int nums[] = {1,3,4,10,9};
        int target = 11;
        int solution[] = twoSum(nums,target);
        
        for (int i = 0; i < solution.length; i++) {
            System.out.println(solution[i]);
        }
    }
}
