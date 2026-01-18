import java.util.Scanner;

public class OptimalSLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NodeOperations list = new NodeOperations();
        
        // Interactive menu
        while (true) {
            System.out.println("\n=== Linked List Operations ===");
            System.out.println("1. Insert Node");
            System.out.println("2. Delete Node"); 
            System.out.println("3. Update Node");
            System.out.println("4. Display List");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    list.InsertNode(sc.nextInt());
                    break;
                    
                case 2:
                    System.out.print("Enter value to delete: ");
                    list.DeleteNode(sc.nextInt());
                    break;
                    
                case 3:
                    System.out.print("Enter old value: ");
                    int oldVal = sc.nextInt();
                    System.out.print("Enter new value: ");
                    list.UpdateNode(oldVal, sc.nextInt());
                    break;
                    
                case 4:
                    System.out.print("Current list (size=" + list.size() + "): ");
                    list.displayList();
                    break;
                    
                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                    
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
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

    public Node FindNode(int data){
        Node current = head;
        while (current != null) {
            if (current.data == data) return current;
            current = current.next;
        }
        return null;
    }

    public void InsertNode(int data){
        Node newNode = new Node(data);
        if (head == null){
            head = tail = newNode;
        } 
        else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void DeleteNode(int data){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == data) {
            head = head.next;
            if (head == null) tail = null;
            size--;
            return;
        }
        Node deletedNode = head;
        while(deletedNode.next != null && deletedNode.next.data != data){
            deletedNode = deletedNode.next;
        }

        if (deletedNode.next != null) {
            deletedNode.next = deletedNode.next.next;
            if (deletedNode.next == null) tail = deletedNode;
            size--;
        }
        else{
            System.out.println("Value not found");
        }
    }

    public void UpdateNode(int oldData, int newData){
        Node nodeToUpdate = FindNode(oldData);
        if (nodeToUpdate != null) {
            nodeToUpdate.data = newData;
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
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }   
}
