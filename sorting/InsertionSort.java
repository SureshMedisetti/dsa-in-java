package sorting;

import java.util.Scanner;

public class InsertionSort {
    static int[] insertionSort(int[] arr, int n){
        for(int i=0;i<n;i++){
            int j=i;
            while(j>0 && arr[j] < arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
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
        insertionSort(arr,n);
        System.out.print("After Sorting :");
        for(int i : arr){
            System.out.print(" "+i);
        }
        System.out.println();
        sc.close();
    }
}
