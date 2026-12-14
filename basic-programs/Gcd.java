
/*
Given two integers a and b, find their GCD using the Euclidean Algorithm. 
The GCD of two numbers is the largest positive integer that divides both numbers exactly.
*/
public class Gcd {
    public int gcd(int a, int b){
        a = Math.abs(a);
        b = Math.abs(b);

        if(a==0 && b==0){
            return 0;
        }
        while(b != 0){
            int temp =b;
            b = a%b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        int n1 = 28;
        int n2 = 92;
        Gcd g = new Gcd();
        System.out.println(g.gcd(n1, n2));
    } 
}