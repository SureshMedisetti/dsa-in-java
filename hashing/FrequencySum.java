package hashing;

import java.util.HashMap;
import java.util.Map;

public class FrequencySum {
    public int sumFreq(int[] arr){
        Map<Integer,Integer> freq = new HashMap<>();
        for(int value : arr){
            freq.put(value,freq.getOrDefault(value, 0)+1);
        }
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        for(int value : freq.values()){
            if(value>highest){
                highest=value;
            }
            if(value<lowest){
                lowest=value;
            }
        }
        return highest+lowest;
    }
    public static void main(String[] args) {
        int arr[] ={1,2,1,2,3,1,2,2,3};
        FrequencySum fs = new FrequencySum();
        System.out.println(fs.sumFreq(arr));
    }
}
