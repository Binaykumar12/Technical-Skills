
class LinkedList {
// Node class
static class Node {
int data;
Node next;
Node(int data) {
this.data = data;
this.next = null;
}
}

private Node head; // head of the list
// Insert at specific position
public void insertAtPosition(int data, int position) {
Node newNode = new Node(data);
// Case 1: insert at beginning (position = 1)
if (position == 1) {
newNode.next = head;
head = newNode;
return;
}
// Traverse to (position-1) node
Node temp = head;
for (int i = 1; i < position - 1 && temp != null; i++) {
temp = temp.next;
}
// If position is invalid
if (temp == null) {
System.out.println("Position out of range!");
return;
}
// Insert the node
newNode.next = temp.next;
temp.next = newNode;
}
// Display the linked list
public void display() {
Node temp = head;
while (temp != null) {
System.out.print(temp.data + " -> ");
temp = temp.next;
}
System.out.println("NULL");
}
// Main method to test
public static void main(String[] args) {
LinkedList list = new LinkedList();
// Insert elements at various positions
list.insertAtPosition(10, 1); // Insert 10 at position 1
list.insertAtPosition(200, 2); // Insert 20 at position 2
list.insertAtPosition(30, 3); // Insert 30 at position 3
list.insertAtPosition(15, 2); // Insert 15 at position 2
System.out.print("Linked List after insertions: ");
list.display();
}
}

