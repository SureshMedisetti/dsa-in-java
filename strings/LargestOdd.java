/*
Given a string s containing digits from 0 to 9, find the largest odd number that appears as a substring of s. 
A substring is a continuous part of the string. Its digits must sit next to each other and stay in their original order.
Return the answer as a string without leading zeros. 
If no odd number can be formed, the answer is the empty string "".
*/
package strings;

public class LargestOdd {
    public String largestOdd(String str){
        int last = -1;
        int first = str.length()-1;
        while(first >= 0){
            int digit = str.charAt(first) - '0';
            if(digit%2 == 1){
                last = first;
                break;
            }
            first--;
        }
        if(last == -1){
            return "";
        }
        first = 0;
        while(first <= last && str.charAt(first) == '0' ){
            first++;
        }
        return str.substring(first,last+1);
    }
    public static void main(String[] args) {
        String str = "00888372322";
        LargestOdd lo = new LargestOdd();
        System.out.println(lo.largestOdd(str));
    }
}
