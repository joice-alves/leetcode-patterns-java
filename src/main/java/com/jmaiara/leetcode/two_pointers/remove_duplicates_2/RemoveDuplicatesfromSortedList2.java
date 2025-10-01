package com.jmaiara.leetcode.two_pointers.remove_duplicates_2;

class ListNode {
    
    int val;

    ListNode next;

    ListNode(int val) { 
        this.val = val; 
    }

    ListNode(int val, ListNode next) { 
        this.val = val; this.next = next; 
    } 
}
 
public class RemoveDuplicatesfromSortedList2 {

    static ListNode removeDuplicatesfromSortedList2(ListNode head) {
        
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        
        while (head != null) {
            // detecta duplicados
            if (head.next != null && head.val == head.next.val) {
                // pula todos os nós com o mesmo valor
                while (head.next != null && head.val == head.next.val) {
                    head = head.next;
                }
                // remove o grupo de duplicados inteiro
                prev.next = head.next;
            } else {
                // se não há duplicado, apenas avança o prev
                prev = prev.next;
            }
            head = head.next;
        }
        
        return dummy.next;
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
        head.next.next.next.next.next.next.next = new ListNode(6);

        ListNode result = removeDuplicatesfromSortedList2(head);
        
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
