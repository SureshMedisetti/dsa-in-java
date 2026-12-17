/*
Given an array of integers, find the element with the second highest frequency. 
If two elements share the same highest frequency, the one with the smaller value is treated as the highest, apply the same rule for the second highest. 
If no valid second highest frequency exists, return -1.
*/


package hashing;

import java.util.HashMap;
import java.util.Map;

public class SecondFreq {
    public int highestSecondFreq(int[] arr){
        if(arr.length == 0){
            return -1;
        }
        Map<Integer,Integer> freq = new HashMap<>();
        for(int value : arr){
            freq.put(value, freq.getOrDefault(value, 0)+1);
        }

        boolean hasHighest = false;
        boolean hasSecond = false;
        int highestFrequency = 0;
        int secondFrequency = 0;
        int highestElement = 0;
        int secondElement = 0;
        for(Map.Entry<Integer,Integer> value : freq.entrySet()){
            int currentFrequency = value.getValue();
            int currentElement = value.getKey();
            if(!hasHighest){
                highestFrequency = currentFrequency;
                highestElement = currentElement;
                hasHighest = true;
            }
            else if(currentFrequency > highestFrequency){
                secondFrequency = highestFrequency;
                secondElement = highestElement;
                hasSecond = true;

                highestFrequency = currentFrequency;
                highestElement = currentElement;
            }
            else if(currentFrequency == highestFrequency){ 
                if(highestElement > currentElement){
                    highestElement = currentElement;
                }
            }
            else {
                if(!hasSecond || currentFrequency > secondFrequency || (currentFrequency == secondFrequency && currentElement < secondElement)){
                    secondFrequency = currentFrequency;
                    secondElement = currentElement;
                    hasSecond=true;
                }
            }
        }
        if(!hasSecond)
            return -1;
        return secondElement;
    }
    public static void main(String[] args) {
        int arr[] = {4,3,9,2,1,4,3,3,4,2,1};
        SecondFreq sf = new SecondFreq();
        System.out.println(sf.highestSecondFreq(arr));
    }
}
