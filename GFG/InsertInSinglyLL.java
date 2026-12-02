/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        this.data = x;
        this.next = null;
    }
} */
class Solution {
    public Node insertPos(Node head, int pos, int val) {
        // code here
        if(pos < 1) return head;
        Node newn = new Node(val);
        if(pos == 1){
            newn.next = head;
            return newn;
        }
        
        Node temp = head;
        for(int i = 1; i < pos-1 && temp != null; i++) temp = temp.next;
        
        newn.next = temp.next;
        temp.next = newn;
        
        return head;
    }
}
