import java.util.Scanner;
class Stockbuysell {
    public int maxProfit(int[] prices) {

        int minPrice = prices[0];
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            if (prices[i] - minPrice > profit) {
                profit = prices[i] - minPrice;
            }
        }

        return profit;
    }
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
       
        System.out.println("Enter length of an array");
        int num = in.nextInt();
         int arr[] = new int[num];
        for(int i = 0;i <= num-1; i++){
            arr[i] = in.nextInt();
        }
        Stockbuysell o = new Stockbuysell();
        int result = o.maxProfit(arr);
        System.out.println("The profit maximum is" + result);
    }
}
