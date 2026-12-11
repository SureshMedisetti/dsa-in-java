/*
Count all digits in a number
*/
public class DigitCount {
    public int digitCount(int n){
        // removes the - and gives absolute value
        int num = Math.abs(n);

        int count = 0;

        if (num == 0)
            return 1;

        while(num > 0){
            num = num/10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = -980;
        DigitCount dc = new DigitCount();
        System.out.println(dc.digitCount(n));
    }
}