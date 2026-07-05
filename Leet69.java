 import java.util.*;
 public class Leet69 {

    int s =0;
    public int mySqrt(int x) {
       
            int  sr= (int)Math.sqrt(x);
             s =(int) Math.floor(sr);
        
        return s;
    }
public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.println("Enter a nummber");
    int n = in.nextInt();
    Leet69 ob = new Leet69();
    int value = ob.mySqrt(n);
    System.out.println(value);
    
}}
