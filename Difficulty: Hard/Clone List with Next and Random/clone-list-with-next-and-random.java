/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node random;

    Node(int x) {
        data = x;
        next = null;
        random = null;
    }
}*/

class Solution {
    public Node deepCopy(Node head1){
        Node temp1=head1;
        Node head2=new Node(-1);
        Node temp2=head2;
        while(temp1!=null){
            Node t=new Node(temp1.data);
            temp2.next=t;
            temp2=temp2.next;
            temp1=temp1.next;
        }
        return head2.next;
    }
    public Node cloneLinkedList(Node head) {
        if(head==null) return null;
        Node b=deepCopy(head);
        HashMap<Node,Node> map=new HashMap<>();
        map.put(null,null);
        Node tempB=b;
        Node tempA=head;
        while(tempA!=null){
            map.put(tempA,tempB);
            tempA=tempA.next;
            tempB=tempB.next;
        }
        tempA=head;
        while(tempA!=null){
            tempB=map.get(tempA);
            tempB.random=map.get(tempA.random);
            tempA=tempA.next;
        }
        return b;
    }
}