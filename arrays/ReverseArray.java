package arrays;

import java.util.Arrays;

public class ReverseArray {
    public int[] reverseArray(int[] arr){
        int[] reversed = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }
    public static void main(String[] args) {
        int arr[] = {3,4,5,2,1,5};
        ReverseArray ra = new ReverseArray();
        int[] result = ra.reverseArray(arr);
        System.out.println(Arrays.toString(result));
    }
}
