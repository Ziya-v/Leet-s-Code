import java.util.Scanner;
import java.util.Arrays;
class TwoSum2 {
    public int[] twoSum(int[] numbers, int target) {
        int[] result = new int[2];
        int l= 0;
        int r = numbers.length-1;
        while( l < r){
            int sum = numbers[l] + numbers[r];
            if( sum == target){
                result[0] = l+1;
                result[1] = r+1;
                return result;

            }
            else if( sum < target){
                l++;
            }
            else{
                r--;
            }
        }
      
return new int[]{-1, -1};
    
}
public static void main(String[] args)
{
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the target");
    int target = in.nextInt();
    System.out.println("Enter the length of array");
    int len = in.nextInt();
    int[] arr = new int[len];

    for(int i = 0; i<arr.length; i++){
        arr[i] = in.nextInt();
    }
    TwoSum2 obj = new TwoSum2();
    int[] result = new int[2];
    result = obj.twoSum(arr, target);
    System.out.println(Arrays.toString(result));
}}