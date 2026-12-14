/*
Given two positive integers n1 and n2, 
return their least common multiple (LCM), 
the smallest positive integer divisible by both numbers.
*/
public class Lcm {
    int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
    public long lcm(int a, int b){
        int gcd2 = gcd(a,b);
        return (long)(a/gcd2)*b;
    }
    public static void main(String[] args) {
        int a = 45;
        int b = 76;
        Lcm l = new Lcm();
        System.out.println(l.lcm(a, b));
    }
}
