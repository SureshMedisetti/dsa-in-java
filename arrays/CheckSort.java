/*
Given an integer array nums, return true if it is sorted in non-decreasing order. Otherwise, return false.
*/

package arrays;

public class CheckSort {
    public boolean isSorted(int[] arr){
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr = {3,5,-4,3,0,8};
        CheckSort cs = new CheckSort();
        System.out.println(cs.isSorted(arr));
    }
}
