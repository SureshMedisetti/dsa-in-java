/*
You are given an integer n.
You need to check whether the number is a palindrome number or not.
Return true if it's a palindrome number, otherwise return false.
*/

public class Palindrome {
    public boolean isPalindrome(int n){
        int revNum = 0;
        int orginal = Math.abs(n);
        int num = Math.abs(n);
        while(num>0){
            int digit = num%10;
            revNum = revNum*10 + digit;
            num /= 10;
        }
        if(orginal == revNum){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int n =12121;
        Palindrome p = new Palindrome();
        System.out.println(p.isPalindrome(n));
    }
}
