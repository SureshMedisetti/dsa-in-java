/*
Given a non-negative integer N, find its factorial.
The factorial of N is written as N! and means:
N! = N * (N - 1) * (N - 2) * ... * 2 * 1
For N = 0, the factorial is defined as 1.
*/


public class Factorial {
    public int factorial(int n){
        if(n<0)
            return -1;
        int fact =1;
        for(int i=2;i<=n;i++){
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        int n =5;
        Factorial f = new Factorial();
        System.out.println(f.factorial(n));
    }
}
