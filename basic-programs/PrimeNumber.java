/*
Given an integer N, determine whether it is a Prime Number or not. 
Return true if it is prime, otherwise return false.
A prime number is a positive integer greater than 1 that has no positive divisors other than 1 and itself.
*/
public class PrimeNumber {
    public boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        if(n<=3){
            return true;
        }
        if(n%2 == 0 || n%3 == 0){
            return false;
        }
        for(int i=5;(long)i*i <= n;i+=6){
            if(n%i==0 || n%(i+2) == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int n = 29;
        PrimeNumber pn = new PrimeNumber();
        System.out.println(pn.isPrime(n));
    }
}
