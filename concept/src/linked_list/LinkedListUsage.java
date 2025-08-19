package linked_list;

import java.util.Iterator;
import java.util.LinkedList;

import static linked_list.ReverseLinkedList.*;

public class LinkedListUsage {
    public static void printList(ReverseLinkedList.ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ReverseLinkedList.ListNode head = new ReverseLinkedList.ListNode(1);
        head.next = new ReverseLinkedList.ListNode(2);
        head.next.next = new ReverseLinkedList.ListNode(3);

        System.out.print("Original: ");
        printList(head);

        ReverseLinkedList.ListNode reversed = reverseList(head);

        System.out.print("Reversed: ");
        printList(reversed);
        ReverseLinkedList.ListNode head2 = new ReverseLinkedList.ListNode(1);
        head2.next = new ReverseLinkedList.ListNode(2);
        head2.next.next = new ReverseLinkedList.ListNode(3);
        head2.next.next.next = new ReverseLinkedList.ListNode(4);
        head2.next.next.next.next = new ReverseLinkedList.ListNode(5);
        ReverseLinkedList.ListNode reversed1 = reverseBetween(head2, 2, 3);
        System.out.println("Reversed in range: ");
        printList(reversed1);

        ReverseLinkedList.ListNode head3 = new ReverseLinkedList.ListNode(1);
        head3.next = new ReverseLinkedList.ListNode(2);
        head3.next.next = new ReverseLinkedList.ListNode(3);
        head3.next.next.next = new ReverseLinkedList.ListNode(4);
        head3.next.next.next.next = new ReverseLinkedList.ListNode(5);
        ReverseLinkedList.ListNode reversed2 = reverseBetween2(head3, 2, 3);
        System.out.println("Reversed in between range: ");
        printList(reversed2);

        LinkedList linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        Iterator iterator = linkedList.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        Iterator iterator1 = linkedList.reversed().iterator();
        while (iterator1.hasNext()) {
            System.out.print(iterator1.next() + " ");
        }
    }
}
