import java.util.*;
public class ContainsDuplicate {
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
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : arr)
        {
            map.put(num, map.getOrDefault(num,0)+1);
        }
        boolean flag = false;
        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            if(e.getValue() > 1)
            {
                flag = true;
            }
        }
        System.out.println(flag);
    }
}
