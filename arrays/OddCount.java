/*
Given an integer array nums, return the number of odd elements present in the array.
*/
package arrays;

public class OddCount {
    public int oddCount(int[] arr){
        int count = 0;
        for(int num : arr){
            if(num % 2 != 0){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr[] = {3,4,2,-2,-7,9};
        OddCount od = new OddCount();
        System.out.println(od.oddCount(arr));
    }
}
