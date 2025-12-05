package ARRAY;
//Problem Statement: Given an array, we have to find the largest element in the array.
//Examples
//Example 1:
//Input: arr[] = {2, 5, 1, 3, 0}
//Output: 5
//Explanation:
//        5 is the largest element in the array.
//
//        Example 2:
//Input: arr[] = {8, 10, 5, 7, 9}
//Output: 10
//Explanation:
//        10 is the largest element in the array.

import java.util.Arrays;

// solution
class Solution{
    private int brute(int[] nums){ //O(N log N)
        Arrays.sort(nums);
        return nums[nums.length - 1];

    }
    public int sol(int[] nums){ //better O(N)
        int largest = Integer.MIN_VALUE;
        for(int i : nums){
            if(i>largest){
                largest = i;
            }
        }
        return largest;
    }
}
public class Largest_element {
    public static void main(String[] args) {
        int arr[] = {8, 10, 5, 7, 9};
        Solution solution = new Solution();
        System.out.println(solution.brute(arr));
    }


}
