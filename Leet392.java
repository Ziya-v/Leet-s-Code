import java.util.Scanner;
public class Leet392 {
    public boolean isSubsequence(String s, String t) {
        int i = 0,j = 0;
        if( t == "" || s == "")
        return false;
        while( (i < s.length()) && (j < t.length())){
            if(s.charAt(i) == t.charAt(j)){
                i++;
            }
            j++;
        }
        return i == s.length();
            
        
    }
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter two strings first subsequence and then original");
        String s = ob.nextLine();
        String t = ob.next();
        Leet392 o = new Leet392();
        boolean val = o.isSubsequence(s,t);
        System.out.println(val);

    }
}
    

