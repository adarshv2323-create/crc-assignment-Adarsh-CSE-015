class Q78 {
    static class Node{
        int data;
        Node next;
        Node(int d){data=d;}
    }

    public static void main(String[] args) {
        Node top=null;

        Node n1=new Node(10);
        n1.next=top;
        top=n1;

        System.out.println(top.data);
    }
}