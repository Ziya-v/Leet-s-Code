import java.util.*;
class Leet58 {

    public int lengthOfLastWord(String s) {
        int count =0;
        String s1 = s.trim();
        for( int i = s1.length()-1; i >= 0; i--){
            if(s1.charAt(i) != ' '){
            count++;
           continue;}
           else if( s1.charAt(i) == ' ')
           break;
        }
        return count;
       
        
    }
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a string");
        String s = obj.nextLine();
        Leet58 o = new Leet58();
        int value = o.lengthOfLastWord(s);
        System.out.println(value);
    }
    }