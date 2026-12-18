
/*
A string is given as an array of characters s. 
Reverse their order in the same array so that the last character comes first, the second-to-last character comes second, and so on. 
The reversal should use only a constant amount of extra memory.
*/
package strings;

public class ReverseString {
    public void reverseString(char[] arr){
        char newArr[] = new char[arr.length];

        for(int i=0;i<arr.length;i++){
            newArr[i] = arr[arr.length-1-i];
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=newArr[i];
        }
    }
    public static void main(String[] args) {
        char arr[] = {'h','e','l','l','o'};

        ReverseString rs = new ReverseString();
        rs.reverseString(arr);
        System.out.println(arr);
    }
}
