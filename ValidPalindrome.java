import java.util.Scanner;
class ValidPalindrome {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();

        String str = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z' ||
                ch >= '0' && ch <= '9') {
                str = str + ch;
            }
        }

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
    public static void main(String [] args){
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter a string");
        String st = ob.nextLine();
        ValidPalindrome o = new ValidPalindrome();
        boolean x = o.isPalindrome(st);
        System.out.println(x);

    }
}
