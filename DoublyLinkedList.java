import java.util.Scanner;

public class DoublyLinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NodeOperations list = new NodeOperations();
        
        // Interactive menu
        while (true) {
            System.out.println("\n=== DOUBLY LINKED LIST OPERATIONS ===");
            System.out.println("1. Insert Node (Tail)");
            System.out.println("2. Delete Node"); 
            System.out.println("3. Display List (Forward)");
            System.out.println("4. Display List (Reverse)");
            System.out.println("5. Get Size");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    list.InsertNode(sc.nextInt());
                    System.out.println("Node inserted successfully!");
                    break;
                    
                case 2:
                    System.out.print("Enter value to delete: ");
                    list.DeleteNode(sc.nextInt());
                    break;
                    
                case 3:
                    System.out.print("Forward: ");
                    list.displayList();
                    break;
                    
                case 4:
                    System.out.print("Reverse: ");
                    list.displayReverse();
                    break;
                    
                case 5:
                    System.out.println("List size: " + list.size());
                    break;
                    
                case 6:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                    
                default:
                    System.out.println("Invalid option! Try 1-6.");
            }
        }
    }
}

class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class NodeOperations{
    private Node head;
    private Node tail;
    private int size;

    public NodeOperations() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void InsertNode(int data){
        Node NewNode= new Node(data);
        if (head == null){
            head = tail = NewNode;
            size++;
            return;
        }
        tail.next=NewNode;
        NewNode.prev=tail;
        tail=NewNode;
        size++;
    }

    public void DeleteNode(int data){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == data) {
            head = head.next;
            if (head == null)
                tail = null;
            else
                head.prev = null;
                size--;
                return;
        }
        Node deletedNode = head;
        while(deletedNode != null && deletedNode.data != data){
            deletedNode = deletedNode.next;
        }
        if (deletedNode != null) {
            if (deletedNode.next != null) {
                deletedNode.next.prev = deletedNode.prev;
            } else {
                tail = deletedNode.prev;
            }
            if (deletedNode.prev != null) {
                deletedNode.prev.next = deletedNode.next;
            }
            size--;
        } else {
            System.out.println("Value not found");
        }
    }

    public int size(){
        return size;
    }

    public void displayList(){
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public void displayReverse(){
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
        System.out.println();
    }
}
