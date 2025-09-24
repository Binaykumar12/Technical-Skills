#include <iostream>
using namespace std;
// Node structure
struct Node {
int data; // data of node
Node* next; // pointer to next node
};
// Function to insert a node at the end (for testing purpose)
void insertAtEnd(Node*& head, int data) {
Node* newNode = new Node();
newNode->data = data;
newNode->next = nullptr;
if (head == nullptr) {
head = newNode;
return;
}
Node* temp = head;
while (temp->next != nullptr) {
temp = temp->next;
}
temp->next = newNode;
}
// Function to delete node by value
void deleteByValue(Node*& head, int value) {
// Case 1: list is empty
if (head == nullptr) {
cout << "List is empty!" << endl;
return;
}
// Case 2: head node itself contains the value
if (head->data == value) {
Node* temp = head;
head = head->next;
delete temp;
cout << "Deleted value " << value << " from the list." << endl;
return;
}
// Case 3: search for the node to delete
Node* current = head;
Node* previous = nullptr;
while (current != nullptr && current->data != value) {
previous = current;
current = current->next;
}
// If value not found
if (current == nullptr) {
cout << "Value " << value << " not found in the list." << endl;
return;
}
// Unlink the node from list
previous->next = current->next;
delete current;
cout << "Deleted value " << value << " from the list." << endl;
}
// Function to display linked list
void display(Node* head) {
Node* temp = head;
while (temp != nullptr) {
cout << temp->data << " -> ";
temp = temp->next;
}
cout << "NULL" << endl;
}
int main() {
Node* head = nullptr;
// Insert some nodes for testing
insertAtEnd(head, 10);
insertAtEnd(head, 20);
insertAtEnd(head, 30);
insertAtEnd(head, 40);
cout << "Original List: ";
display(head);
// Delete a value
deleteByValue(head, 20); // Delete 20
cout << "List after deleting 20: ";
display(head);
// Try deleting a non-existing value
deleteByValue(head, 50); // Value not in list
// Delete head value
deleteByValue(head, 10); // Delete 10 (head)
cout << "List after deleting head (10): ";
display(head);
return 0; }
