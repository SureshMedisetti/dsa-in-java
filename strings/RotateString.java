/*
Given two strings s and goal, return true if s can become goal after zero or more shifts; otherwise, return false.
Each shift moves the first character of the string to its end.
*/

package strings;

public class RotateString {
    public boolean rotateString(String str, String goal){
        if(!(str.length() == goal.length())){
            return false;
        }

        String doubled = str + goal;

        return doubled.contains(goal);
    }
    public static void main(String[] args) {
        RotateString rs = new RotateString();
        String str = "water";
        String goal = "terwa";
        System.out.println(rs.rotateString(str, goal));
    }
}
