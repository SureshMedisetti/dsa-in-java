/*
Given a positive integer N, find and return the total count of its divisors.
A divisor is any positive integer that divides N completely, leaving a remainder of 0.
*/


public class Divisors {
    public int divisors(int n){
        int count=0;

        for(int i=1;i*i<=n;i++){
            if(n%i == 0){
                if(i*i == n){
                    count++;
                }else{
                    count += 2;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int n = 86;
        Divisors d = new Divisors();
        System.out.println(d.divisors(n));
    }
}
