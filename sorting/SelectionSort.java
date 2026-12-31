/*
Given an integer array arr, sort its values from smallest to largest using selection sort. 
Selection sort finds the smallest value still left to sort and puts it in the next position.
Ex:
Input: arr = [29, 10, 14, 37, 13]
Output: [10, 13, 14, 29, 37]
*/

package sorting;

import java.util.Scanner;

public class SelectionSort {
    static int[] selectionSort(int[] arr, int n){
        for(int i=0;i<n-1;i++){
            int min = i;
            for(int j=i;j<n;j++){
                if(arr[j]<arr[min]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        return arr;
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
        selectionSort(arr,n);
        System.out.print("After Sorting :");
        for(int i : arr){
            System.out.print(" "+i);
        }
        System.out.println();
        sc.close();
    }
}
