/*
Given a non-negative integer n, return the sum of all natural numbers from 1 to n using recursion.
Implement the solution using:
Parameterized recursion, where the sum calculated so far is carried as a parameter.
Functional recursion, where each call returns the answer for a smaller value.
*/

package recursion;

public class TotalSum {
    static int totalSum(int sum, int n){
        if(n == 0){
            return sum;
        }
        
        return totalSum(sum + n, n-1);
    }

    static int para(int n){
        return totalSum(0,n);
    }

    static int function(int n){
        if(n == 0){
            return 0;
        }
        return n + function(n-1);
    }
    public static void main(String[] args) {

        System.out.print("Using Parameterized Recursion: ");
        System.out.println(TotalSum.para(5));

        System.out.print("Using Funtional Recursion: ");
        System.out.println(TotalSum.function(6));
    }
}
