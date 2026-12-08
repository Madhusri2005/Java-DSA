import java.util.Arrays;
import java.util.Scanner;

public class PlusOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements: ");
        for(int i = 0;i < n;i++)
        {
            arr[i] = sc.nextInt();
        }
        for(int i = n-1;i >= 0;i--)
        {
            if(arr[i] < 9)
            {
                arr[i]++;
                System.out.println(new String(Arrays.toString(arr)));
                return;
            }
            arr[i] = 0;
        }
        int[] result = new int[1+n];
        result[0] = 1;
        System.out.println(new String(Arrays.toString(result)));
    }
}
