public class LinkedList {
    Node head;
    int size;
    
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    
    public int getSize() {
        return size;
    }
    
    public LinkedList copy() {
        LinkedList newList = new LinkedList();
        Node current = head;
        while (current != null) {
            newList.add(current.data);
            current = current.next;
        }
        return newList;
    }
}