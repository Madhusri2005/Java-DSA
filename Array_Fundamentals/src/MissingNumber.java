import java.util.*;
public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for(int i =0;i < n;i++)
        {
            arr[i] = sc.nextInt();
        }
        int total = n * (n +1)/2;
        int sum = 0;
        for(int i = 0;i < n;i++)
        {
            sum += arr[i];
        }
        System.out.println("Missing Number: "+ (total - sum));
    }
}
