package linked_list;

public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
        }
    }

//    Original: 1 -> 2 -> 3 -> null
//    Reversed: 3 -> 2 -> 1 -> null
        public static ListNode reverseList(ListNode head) {
            ListNode prev = null;
            ListNode curr = head;

            while (curr != null) {
                ListNode nextNode = curr.next;  // save next
                curr.next = prev;               // reverse the link
                prev = curr;                    // move prev forward
                curr = nextNode;                // move curr forward
            }

            return prev;  // new head of the reversed list
        }


    public static ListNode reverseBetween(ListNode head, int m, int n) {
        if (head == null || m == n) return head;

        ListNode dummy = new ListNode(0); // Dummy node simplifies head reversal
        dummy.next = head;
        ListNode pre = dummy;

        // Move `pre` to the node just before position m
        for (int i = 1; i < m; i++) {
            pre = pre.next;
        }

        ListNode start = pre.next;     // First node in the sublist to be reversed
        ListNode then = start.next;    // The node that will be moved to the front

        // Reverse nodes between m and n
        for (int i = 0; i < n - m; i++) {
            start.next = then.next;
            then.next = pre.next;
            pre.next = then;
            then = start.next;
        }

        return dummy.next;
    }



    public static ListNode reverseBetween2(ListNode head, int m, int n) {
        int currentPos = 1;
        ListNode currentNode = head;
        ListNode start = head;
        while (currentPos < m) {
            start = currentNode;
            currentNode = currentNode.next;
            currentPos++;
        }
        ListNode newList = null;
        ListNode tail = currentNode;
        while(currentPos >=m && currentPos<=n){
            ListNode next = currentNode.next;
            currentNode.next = newList;
            newList = currentNode;
            currentNode = next;
            currentPos++;
        }
        start.next = newList;
        tail.next = currentNode;
        return m > 1 ? head: newList;
    }

}
