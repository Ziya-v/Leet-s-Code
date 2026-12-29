import java.util.Scanner;
public class RemoveDuplicates {
        public int removeDuplicates(int[] nums) {

            int j = 0;
            for( int i = 1; i < nums.length; i++){
                if( nums[i] != nums[j]){
                    j++;
                    nums[j] = nums[i];
                }
            }
            return(j + 1);
        }
        public static void main(String[] args){
            Scanner in = new Scanner(System.in);
            System.out.println("Enter length of an array");
            int l = in.nextInt();
            int[] a = new int[l];
            for( int i = 0; i < l; i++){
                a[i] = in.nextInt();}
                RemoveDuplicates ob = new RemoveDuplicates();
                int x = ob.removeDuplicates(a);
                System.out.println(x);
            }
    }


