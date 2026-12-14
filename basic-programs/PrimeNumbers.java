/*
Given an integer N, Print all the prime number upto N.
A prime number is a positive integer greater than 1 that has no positive divisors other than 1 and itself.
*/

public class PrimeNumbers {
    public static boolean isPrime(int n){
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
        for(int i=1;i<=n;i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }
}