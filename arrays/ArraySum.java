/*
Given an integer array nums, return the sum of all its elements.
*/
package arrays;

public class ArraySum {
    public int arraySum(int[] arr){
        int sum = 0;
        for(int num : arr){
            sum += num;
        }
        return sum;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        ArraySum as = new ArraySum();
        System.out.println(as.arraySum(arr));
    }
}
