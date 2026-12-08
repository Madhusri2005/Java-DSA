import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class IntersectionOfArraysII {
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
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : arr1)
        {
            map.put(num, map.getOrDefault(num,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int num : arr2)
        {
            if(map.containsKey(num))
            {
                list.add(num);
                map.put(num, map.get(num)-1);
                if(map.get(num) == 0)
                {
                    map.remove(num);
                }
            }
        }
        System.out.println(list);
    }
}
