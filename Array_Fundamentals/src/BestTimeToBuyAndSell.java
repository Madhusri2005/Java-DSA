import java.util.Scanner;

public class BestTimeToBuyAndSell {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter prices: ");
        for(int i = 0;i < n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int profit = 0;
        int buy = arr[0];
        int sell = arr[0];
        for(int i = 1;i < n;i++)
        {
            if(buy > arr[i])
            {
                buy = arr[i];
                sell = buy;
            }
            if(sell < arr[i])
            {
                sell = arr[i];
                profit = Math.max(profit,sell-buy);
            }
        }
        System.out.println("Maximum Profit: "+profit);
    }
}
