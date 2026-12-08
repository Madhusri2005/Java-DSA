import java.util.Arrays;
import java.util.Scanner;

public class ValidPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sentence: ");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while(i < s.length())
        {
            char ch = s.charAt(i);
            if(Character.isUpperCase(ch))
            {
                char c = (char) (ch + 32);
                sb.append(c);
            }
            else if(Character.isLowerCase(ch))
            {
                sb.append(ch);
            }
            else if(Character.isDigit(ch))
            {
                sb.append(ch);
            }
            i++;
        }
        String str = sb.toString();
//        String reversed = "";
//        for(int j = str.length()-1;j >= 0;j--)
//        {
//            reversed += str.charAt(j);
//        }
        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length-1;
        while(left <= right)
        {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        String reversed = new String(arr);
        System.out.println(reversed);
        if(str.equals(reversed))
        {
            System.out.println("Valid Palindrome");
            return;
        }
        System.out.println("Invalid");
    }
}
