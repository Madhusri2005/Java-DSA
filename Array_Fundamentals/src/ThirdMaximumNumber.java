import java.util.Scanner;

public class ThirdMaximumNumber {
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
        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;
        for(int i = 0;i < n;i++)
        {
            if(first < arr[i])
            {
                third=second;
                second = first;
                first = arr[i];
            }
            else if(second < arr[i] && arr[i] != first)
            {
                third = second;
                second = arr[i];
            }
            else if(third < arr[i] && arr[i] != second && arr[i] != first)
            {
                third = arr[i];
            }
        }
        if(third == Long.MIN_VALUE)
        {
            third = first;
        }
        System.out.println(third);
    }
}
