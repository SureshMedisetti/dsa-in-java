package strings;

public class LongestPrefix {
    public String longestPrefix(String[] texts){
        if(texts.length == 0){
            return "";
        }
        String first = texts[0];

        for(int i =0 ;i<first.length();i++){
            for(int j=1;j<texts.length;j++){
                if(i >= texts[j].length() || texts[j].charAt(i) != first.charAt(i) ){
                    return first.substring(0,i);
                }
            }
        }
        return first;
    }
    public static void main(String[] args) {
        String[] texts = {"train","track","trace"};
        LongestPrefix lp = new LongestPrefix();
        System.out.println(lp.longestPrefix(texts));
    }
}
