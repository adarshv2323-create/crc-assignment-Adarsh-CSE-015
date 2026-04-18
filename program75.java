class Q75 {
    static class Node{
        int data;
        Node prev,next;
        Node(int d){data=d;}
    }

    public static void main(String[] args) {
        Node head=new Node(1);
        Node second=new Node(2);

        head.next=second;
        second.prev=head;

        System.out.println(head.data+" "+head.next.data);
    }
}