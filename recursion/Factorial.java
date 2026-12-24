package recursion;

public class Factorial {
    static long factorial(int n){
        if(n == 0){
            return 1;
        }
        return n*factorial(n-1);
    }
    public static void main(String[] args) {
        System.out.println(Factorial.factorial(5));
    }
}
