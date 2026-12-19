/*
Given a string s, check whether it is a valid palindrome.
A valid palindrome reads the same forward and backward after converting all uppercase letters to lowercase and removing all non-alphanumeric characters.
Alphanumeric characters include letters and digits.
Return true if the string is a valid palindrome, otherwise return false.
*/

package strings;

public class Palindrom {
    private boolean isAlphaNumeric(char ch){
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9');
    }
    private char toLower(char ch){
        if(ch >= 'A' && ch <= 'Z'){
            return (char)(ch+32);
        }
        return ch;
    }
    public boolean isPalindrome(String str){
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(isAlphaNumeric(ch)){
                sb.append(toLower(ch));
            }
        }
        String original = sb.toString();
        String text = sb.reverse().toString();
        
        return original.equals(text);
    }
    public static void main(String[] args) {
        String str = "Race Car";
        Palindrom p = new Palindrom();
        System.out.println(p.isPalindrome(str));
    }
}
