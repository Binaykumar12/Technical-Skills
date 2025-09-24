// wap to print middle element of a linkedlist

class MidElement{
     static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
     }
     Node head;

     void printMiddle(){
        Node slow=head,fast =head;
        while( fast != null && fast.next !=null){
            slow=slow.next;
            fast = fast.next.next;
        }
        if(slow!=null){
            System.out.println("Middle element: "+slow.data);

        }
     }

     public static void main(String []args){
        MidElement li= new MidElement();
        li.head= new Node(1);
        li.head.next=new Node(2);
        li.head.next.next=new Node(3);
        li.head.next.next.next=new Node(4);
        li.head.next.next.next.next=new Node(5);
        li.printMiddle();
     }
}
