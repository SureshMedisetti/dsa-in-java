/*
You are given an integer n. 
Return the integer formed by placing the digits of n in reverse order.
*/


public class RevNumber {
    public int revNumber(int n){
        boolean isNegative = (n<0);
        int revNum = 0;
        int num = Math.abs(n);
        while(num>0){
            int digit = num%10;
            revNum = revNum*10 + digit;
            num /= 10;
        }
        if(isNegative){
            return -revNum;
        }
        return revNum;
    }
    public static void main(String[] args) {
        int n =37278324;
        RevNumber rn = new RevNumber();
        System.out.println(rn.revNumber(n));
    }
}
