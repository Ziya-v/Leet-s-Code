import java.util.Scanner;
class ReverseString {
    public void reverseString(char[] s) {
        int l = 0;
        int r = s.length-1;
        while( l < r){
                char temp = s[l];
                s[l] = s[r];
                s[r] = temp;

                r--;
                l++;
        }
         for (char ch : s) {
            System.out.print(ch + " ");
        }
    }
    public static void main(String[] args){
        Scanner ob = new Scanner(System.in);

        System.out.println("Enter number of characters in array");
        int n = ob.nextInt();
        char ar[] = new char[n];
        for(int i = 0; i<n;i++){
        ar[i] = ob.next().charAt(0);
    }
        ReverseString o = new ReverseString();
        o.reverseString(ar);        
        
    }

}