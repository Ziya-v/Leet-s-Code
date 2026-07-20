import java.util.Scanner;

class Leet11 {
    public int maxArea(int[] height) {
        int l = 0;
        int r = height.length-1;
        int area = 1;
        int maxarea = 0;
        while( l<= r){
            int width = r - l;
            int h = Math.min(height[l], height[r]);
            area = width * h;

            maxarea = Math.max(maxarea, area);
             if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }

            
        }
        return maxarea;
    }
        public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        
        System.out.println("Enter length of array");
        int n = obj.nextInt();
        int[] arr =new int[n];
        for(int i = 0; i<n; i++){
            arr[i] = obj.nextInt();
        }
        Leet11 ob = new Leet11();
        int val = ob.maxArea(arr);
        System.out.println(val);
    }
}