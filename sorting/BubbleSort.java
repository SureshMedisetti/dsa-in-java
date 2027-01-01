/*
An integer array arr is given. Rearrange all values in non-decreasing order by applying the bubble sort algorithm.
During every pass, adjacent values must be compared. Whenever a left value is greater than a right value, both values must be swapped. Return the sorted array.

Example 1
Input: arr = [5, 1, 4, 2, 8]
Output: [1, 2, 4, 5, 8]
Explanation: Larger values move right after adjacent swaps. Value 8 stays near the end, and values 5 and 4 move right until the final order becomes sorted.

*/

package sorting;

import java.util.Scanner;

public class BubbleSort {
    static void bubbleSort(int[] arr, int n){
        for(int i=n-1;i>0;i--){
            boolean isSwap = false;
            for(int j=0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                    isSwap = true;
                }
            }
            // If no swap are happen then it is sorted. So break loop
            if(!isSwap){
                break;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of Array :");
        int n = sc.nextInt();
        sc.nextLine();
        int arr[] = new int[n];
        System.out.println("Enter Elements in Array :");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
            sc.nextLine();
        }
        bubbleSort(arr,n);
        System.out.print("After Sorting :");
        for(int i : arr){
            System.out.print(" "+i);
        }
        System.out.println();
        sc.close();
    }
}
