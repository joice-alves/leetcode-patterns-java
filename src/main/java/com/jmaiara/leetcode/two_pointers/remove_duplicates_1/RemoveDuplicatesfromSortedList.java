package com.jmaiara.leetcode.two_pointers.remove_duplicates_1;

class ListNode {
    
    int val;

    ListNode next;

    ListNode(int val) { 
        this.val = val; 
    }

    ListNode(int val, ListNode next) { 
        this.val = val; 
        this.next = next; 
    }
}
 
public class RemoveDuplicatesfromSortedList {

    static ListNode removeDuplicatesfromSortedList(ListNode head) {
        
        ListNode current = head;

        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }
    public static void main( String[] args ) {
        //Mount the singly linked list
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(3);
        head.next.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next.next = new ListNode(5);

        ListNode result = removeDuplicatesfromSortedList(head);
        
        printList(result);
    }
    private static void printList(ListNode head) {
        ListNode current = head;

        while (current != null) {
            System.out.println(current.val);
            if (current.next != null) {
                System.out.println("-->");
            }
            current = current.next;
        }
        System.out.println();
    }

    
}
