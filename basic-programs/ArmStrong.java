/*
-> Given an integer N, determine whether it is an Armstrong number or not. 
Return true if it is an Armstrong number, otherwise return false.
-> An Armstrong number,
also known as a Narcissistic number,
is a number that is equal to the sum of its own digits, 
where each digit is raised to the power of the total number of digits.
*/

public class ArmStrong {
    public boolean armStrong(int n){
        if(n<0)
            return false;
        int num =n;
        int armstrong=0;
        while(num>0){
            int digit = num%10;
            armstrong = (digit*digit*digit) + armstrong;
            num /= 10;
        }
        if (armstrong == n)
            return true;
        return false;
    }
    public static void main(String[] args) {
        int n = 153;
        ArmStrong as = new ArmStrong();
        System.out.println(as.armStrong(n));
    }
}
