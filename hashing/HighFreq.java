/*
Given an array of integers, return the value that occurs the maximum number of times.
If multiple values occur for the same number of times, return the smallest among them.
If the array is empty return -1.
*/


package hashing;

import java.util.HashMap;
import java.util.Map;

public class HighFreq {
    public int highestFreq(int[] arr){
        if(arr.length == 0){
            return -1;
        }
        int ans = arr[0];
        int highestFrequency =0;
        Map<Integer,Integer> freq = new HashMap<>();
        for(int value : arr){
            int currFreq = freq.getOrDefault(value, 0)+1;
            freq.put(value, currFreq);

            if(currFreq > highestFrequency || (currFreq == highestFrequency && ans > value)){
                ans = value;
                highestFrequency = currFreq;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {4,3,9,2,1,4,3};
        HighFreq hf = new HighFreq();
        System.out.println(hf.highestFreq(arr));
    }
}
