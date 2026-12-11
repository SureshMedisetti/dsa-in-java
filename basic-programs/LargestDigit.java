/*
Given an integer n, find the largest digit present in it.
*/

public class LargestDigit {
    public int largestDigit(int n){
        int largest = 0;
        n = Math.abs(n);
        if(n==0){
            return 0;
        }
        while(n>0){
            int digit = n%10;
            if(digit>largest){
                largest = digit;
            }
            n /= 10;
        }
        return largest;
    }
    public static void main(String[] args) {
        int n = 78324;
        LargestDigit ld = new LargestDigit();
        System.out.println(ld.largestDigit(n));
    }
}
