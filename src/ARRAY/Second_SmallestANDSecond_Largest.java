package ARRAY;

import java.util.Arrays;

//Problem Statement: Given an array, find the second smallest and second largest element in the array. Print ‘-1’ in the event that either of them doesn’t exist.
//Example 1:
//Input: [1, 2, 4, 7, 7, 5]
//Output:
//Second Smallest : 2
//Second Largest : 5
//Explanation:  The elements are sorted as 1, 2, 4, 5, 7, 7.
//Hence, the second smallest element is 2, and the second largest element is 5.
//
//Example 2:
//Input: [1]
//Output:
//Second Smallest : -1
//Second Largest : -1
//Explanation:  Since there is only one element in the array, it is both the largest and smallest element.
//Therefore, there is no second smallest or second largest element present.
class Solution {
    public int[] brute(int[] nums) {
        if (nums.length == 1 || nums.length == 0) {
            return new int[]{-1, -1};
        }
        Arrays.sort(nums);
        return new int[]{nums[1], nums[nums.length - 2]};
    }

    public int[] better(int[] nums) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i : nums) {
            largest = Math.max(largest, i);
            smallest = Math.min(smallest, i);
        }
        int secondLarest = Integer.MIN_VALUE, secondSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > secondLarest && nums[i] != largest) {
                secondLarest = nums[i];
            }
            if (nums[i] < secondSmallest && nums[i] != smallest) {
                secondSmallest = nums[i];
            }
        }
        return new int[]{secondSmallest, secondLarest};
    }
}
public class Second_SmallestANDSecond_Largest {
    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 7 , 7 , 5};
        solution sol = new solution();
        int[] ar = sol.better(arr);
        for(int i : ar){
            System.out.print(i + " ");
        }
    }
}
