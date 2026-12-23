/*
Given two strings s and t, the task is to check whether both strings are anagrams of each other.
Two strings are called anagrams when they contain the same characters with the same frequency, but the order of characters can be different.
*/
package strings;

public class ValidAnagram {
    public boolean isAnagram(String str1, String str2){
        if((str1.length() != str2.length())){
            return false;
        }
        int[] frequency = new int[26];
        for(int i=0;i<str1.length();i++){
            frequency[str1.charAt(i) - 'a']++;
            frequency[str2.charAt(i) - 'a']--;
        }

        for(int f : frequency){
            if(f!=0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        ValidAnagram va = new ValidAnagram();
        String str1 = "silent";
        String str2 = "listen";
        System.out.println(va.isAnagram(str1, str2));
    }
}
