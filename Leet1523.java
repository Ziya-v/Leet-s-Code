import java.util.Scanner;
class Leet1523 {
    public int countOdds(int low, int high) {
        int count =0;
        for( int i = low; i<=high; i++){
            if(i % 2 != 0 ){
                i++;
                count++;

            }
        }
        return count;
        
    }
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter a number lower limit");
        int low = ob.nextInt();
        System.out.println("Enter a number upper limit");
        int high = ob.nextInt();
        Leet1523 o =new Leet1523();
        int value = o.countOdds(low,high);
        System.out.println(value);
    }
}