//First Linked List Program Hehe ~Shubhangi
 import java.util.Scanner;
//Linked List Declaration Part
class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
        this.next = null;
    }
}
// Function Definition
public class LLPalindrome {
        public boolean isPalindrome(ListNode head) {
            ListNode slow = head;
            ListNode fast = head;
            // to find the middle and last node
            while( (fast != null) && (fast.next != null)){
                slow = slow.next; // slow stores the middle node
                fast = fast.next.next; // fast stores the last node

            }
        // For reversing the second half of the linked list so that can be compared easily using the two pointer
            ListNode prev = null; //used to store new reverse list as we break the links in the second half and build the second half in reverse order
            ListNode current = slow; //Initial for reversal

            while( current != null){ // The end node is also reversed

                ListNode newNode = current.next; // Stores next node so that on reversal of the link the rest nodes are not lost
                current.next = prev; // To make the middle one the last node
                prev = current;
                current = newNode;// Swapping
            }
        // For Comparing the first half and the second half
            ListNode first = head; // Assume LL is 1-2-3-3-2-1   after reversal 1(first)-2-3-1(second)-2-3
            ListNode second = prev;

            while (second != null){
                if(first.val != second.val) // Any mismatch leads to disapproving LinkedList
                    return false;
                first = first.next; // Not false then move pointers ahead
                second = second.next;

            }
            return true; // Otherwise Palindrome
        }
        public static void main( String[] args){
            Scanner ob = new Scanner(System.in);

            System.out.println("Enter the number of nodes in LinkedList");// Asking number of nodes in LL
            int n = ob.nextInt();
            ListNode head = null;
            ListNode tail = null;
            // INSERTION OF VALUES
            for( int i = 0; i < n; i++){
                int value = ob.nextInt(); // VALUE OF NODE THAT IS DATA IS INPUT
                ListNode newNode = new ListNode(value); //A NEW LISTNODE CREATED THAT STORES ENTERED VALUE

                if( head == null) { // FOR EMPTY LINKED LIST
                    head = newNode;
                    tail = newNode;
                }
                else{
                    tail.next = newNode; // FOR NON-EMPTY LINKED LIST
                    tail = newNode;
                }

            }
            LLPalindrome obj = new LLPalindrome();
            boolean res = obj.isPalindrome(head);
            System.out.println(res);

        }

    }

