import java.util.*;
class LinkedList8{
    Node head;
    void insert(int num)
    {
        Node node = new Node(num);
        if(head == null)
        {
            head = node;
        }
        else
        {
            Node temp = head;
            while(temp.next != null)
            {
                temp = temp.next;
            }
            temp.next = node;
        }
    }
    boolean hasCycle()
    {
        Node fast = head;
        Node slow = head;
        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
            while(slow == fast)
            {
                return true;
            }
        }
        return false;
    }
    void print()
    {
        Node temp = head;
        while(temp  != null)
        {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class LinkedListCycle {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        LinkedList8 ll = new LinkedList8();
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Enter elements: ");
        for(int i = 0;i < n;i++) {
            int num = sc.nextInt();
            ll.insert(num);
        }
        ll.print();
        System.out.println("Enter new element");
        int data = sc.nextInt();
        System.out.println("Enter position: ");
        int pos = sc.nextInt();

        ll.print();

    }

}
