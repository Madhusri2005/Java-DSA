import java.util.Arrays;
import java.util.Scanner;

public class MergeSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array1 size:");
        int n1 = sc.nextInt();
        System.out.println("Enter array2 size:");
        int n2 = sc.nextInt();
        int[] arr1 = new int[n1+n2];
        System.out.println("Enter array 1 elements: ");
        for(int i = 0;i < n1;i++)
        {
            arr1[i] = sc.nextInt();
        }

        int[] arr2 = new int[n2];
        System.out.println("Enter array 2 elements: ");
        for(int i = 0;i < n2;i++)
        {
            arr2[i] = sc.nextInt();
        }
        int i = n1 -1;
        int j = n2 - 1;
        int k = n1+n2-1;
        while(i >= 0 && j >= 0) {
            if (arr1[i] > arr2[j]) {
                arr1[k--] = arr1[i--];

            } else {
                arr1[k--] = arr2[j--];
            }
        }
        while(j >= 0)
        {
            arr1[k--] = arr2[j--];
        }

        System.out.println(Arrays.toString(arr1));
    }
}
