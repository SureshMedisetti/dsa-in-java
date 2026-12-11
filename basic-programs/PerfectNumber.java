public class PerfectNumber {
    public boolean isPerfect(int n){
        int perfect =0;
        for(int i=1;i<n;i++){
            if(n % i == 0){
                perfect += i;
            }
        }
        if(perfect == n){
            return true;
        }
        return false;
    }    
    public static void main(String[] args) {
        int n = 6;
        PerfectNumber pn = new PerfectNumber();
        System.out.println(pn.isPerfect(n));
    }
}
