/*
You are given an integer array nums sorted in non-decreasing order.
Let k be the number of distinct elements in nums.
Your task is to:
Modify nums in-place so that its first k elements contain each distinct value exactly once, in sorted order.
Return k.
Only the first k elements of nums are checked. 
The remaining elements can have any value, and you do not need to change the length of the array.

Example 1:
Input: nums = [1,1,2]
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
*/

package leetcode;

import java.util.Arrays;

public class Problem26 {
    public int removeDuplicates(int[] nums) {
        int n = 1; // number of unique elements found so far

        for (int i = 1; i < nums.length; i++) {
            // compare with the last unique element
            if (nums[n - 1] != nums[i]) {
                nums[n] = nums[i];
                n++;
            }
        }
        return n;
    }

    public static void main(String[] args) {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        Problem26 solution = new Problem26();
        int k = solution.removeDuplicates(nums);

        System.out.println(Arrays.toString(Arrays.copyOf(nums, k)));
    }
}
