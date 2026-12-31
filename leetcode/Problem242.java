package leetcode;

public class Problem242 {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i) - 'a']++;
            arr[t.charAt(i) - 'a']--;
        }
        for(int i : arr){
            if(i != 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "listen";
        String t = "silent";
        Problem242 obj = new Problem242();
        System.out.println(obj.isAnagram(s, t));
    }
}
