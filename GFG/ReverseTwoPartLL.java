/* Structure of linked list Node
class Node
{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public static Node reverse(Node head, int k) {
        // code here
        Node first = head;
        Node temp = head;
        Node prev = null;
        Node next = temp.next;
        while(k != 0 && temp != null){
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
            
            k--;
        }
        head = prev;
        prev = null;
        
        while(temp != null){
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        first.next = prev;
        return head;
    }
}
