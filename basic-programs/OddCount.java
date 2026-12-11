/**
 * Count all odd digits in a number
 */
public class OddCount {
    public int oddCount(int n){
        // removes the - and gives absolute value
        int num = Math.abs(n);
        int count = 0;
        int digit;
        while(num > 0){
            digit = num % 10;
            if(digit%2 != 0){
                count++;
            }
            num = num/10;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 857923926;
        OddCount oc = new OddCount();
        System.out.println(oc.oddCount(n));
    }
}