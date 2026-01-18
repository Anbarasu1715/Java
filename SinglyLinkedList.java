class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class NodeOperations{
    private Node head;

    public void InsertNode(int data){
        Node NewNode = new Node(data);
        if (head==null){
            head=NewNode;
            return;
        }
        Node current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = NewNode;
    }

    public void DeleteNode(int value){
        if (head == null){
            System.out.println("List is empty");
            return;
        }
        if (head.data == value){
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null && current.next.data != value){
            current = current.next;
        }
        if (current.next != null){
            current.next=current.next.next;
        }
    }

    public void UpdateNode(int oldValue, int newValue) {
        if (head == null || !search(oldValue)) {
            System.out.println("Value not found or list empty");
            return;
        }
        Node current = head;
        while (current.data != oldValue) {
            current = current.next;
        }
        current.data = newValue;
    }


    public boolean search(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) return true;
            current = current.next;
        }
        return false;
    }


    public void PrintList(){
        Node current = head;
        while (current != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

}

public class SinglyLinkedList{
    public static void main(String[] args) {
        NodeOperations list = new NodeOperations();
        //get input from user and perform operations
        list.InsertNode(10);
        list.InsertNode(20);   
        list.InsertNode(30);
        list.InsertNode(40);
        list.InsertNode(50);
        list.PrintList(); // 10 -> 20 -> 30 -> null
        list.UpdateNode(20, 25);
        list.PrintList(); // 10 -> 25 -> 30 -> null
        list.DeleteNode(10);
        list.DeleteNode(40);
        list.PrintList(); // 25 -> 30 -> null

    }
}