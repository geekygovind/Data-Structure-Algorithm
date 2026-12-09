/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public int lengthOfLoop(Node head) {
        // code here
        Node first = head;
        Node sec = head;
        
        while(sec != null && sec.next != null){
            first = first.next;
            sec = sec.next.next;
            
            if(first == sec){
                int c = 1;
                
                Node temp = first.next;
                
                while(temp != first){
                    c++;
                    temp = temp.next;
                }
                return c;
            }
        }
        return 0;
    }
}







