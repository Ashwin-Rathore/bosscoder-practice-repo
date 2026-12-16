package Bosscoder_Module_2.Session5_8Aug.LinkedList;

public class Node {

    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

     Node slow = head;
        Node fast = head;
        boolean flag = false;
        Node mynode = null;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                mynode = fast.Node;
                break; 
            }
        }

        return mynode;
}

class LinkedList {

     public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        boolean flag = false;
        ListNode mynode = null;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                mynode = fast
                break; 
            }
        }

        return mynode;
    
    }
    }

 public static void main(String[] args) {

        LinkedList list = new LinkedList();

        Node head = null;

        head = list.insert(null, 10);
        head = list.insert(head, 20);
        head = list.insert(head, 30);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}



