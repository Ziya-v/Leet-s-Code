import java.util.Scanner;
import java.util.Arrays;
class MissingNum {
    public int missingNumber(int[] nums) {
        int sum = 0;
        int n = nums.length;
        int expectedsum = ((n)*(n + 1)) / 2;
        for ( int i = 0; i <= nums.length - 1; i++)
        {
            
            sum = sum + nums[i]; 
            


    }
    int res = expectedsum - sum;

    return res;
}
public static void main(String[] args)
{
    Scanner in = new Scanner(System.in);
    System.out.println("Enter the length of array");
    int len = in.nextInt();
    int[] arr = new int[len];
    System.out.println("Enter array in sequence where elements are from 0 to n and miss only one element.");
    for(int i = 0; i<arr.length; i++){
        arr[i] = in.nextInt();
    }
    MissingNum obj = new MissingNum();
    int result = obj.missingNumber(arr);
    System.out.println("The missing Number is below:-");
    System.out.println(result);
}
}