/* Structure of linked list Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/
class Solution {
    public ArrayList<Node> mergeList(Node head1, Node head2) {
        // code here
        
        ArrayList<Node> r = new ArrayList<>();
        Node temp = head1;
        Node n = null;
        
        while(temp != null && head2 != null){
            n = temp.next;
            temp.next = head2;
            head2 = head2.next;
            temp.next.next = n;
            temp = n;
        }
        r.add(head1);
        r.add(head2);
        
        return r;
    }
}
