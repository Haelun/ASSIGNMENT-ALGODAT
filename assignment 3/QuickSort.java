public class QuickSort {
    public static void sort(LinkedList list) {
        if (list.head == null) return;
        list.head = quickSort(list.head, getTail(list.head));
    }
    
    private static Node quickSort(Node head, Node tail) {
        if (head == null || head == tail) {
            return head;
        }
        
        Node[] partitioned = partition(head, tail);
        Node newHead = partitioned[0];
        Node pivot = partitioned[1];
        
        if (newHead != pivot) {
            Node temp = newHead;
            while (temp.next != pivot) {
                temp = temp.next;
            }
            temp.next = null;
            
            newHead = quickSort(newHead, temp);
            
            temp = getTail(newHead);
            temp.next = pivot;
        }
        
        pivot.next = quickSort(pivot.next, tail);
        
        return newHead;
    }
    
    private static Node[] partition(Node head, Node tail) {
        Node pivot = tail;
        Node prev = null;
        Node current = head;
        Node newHead = null;
        Node newTail = null;
        
        while (current != pivot) {
            if (current.data < pivot.data) {
                if (newHead == null) {
                    newHead = current;
                }
                prev = current;
                current = current.next;
            } else {
                if (prev != null) {
                    prev.next = current.next;
                }
                Node temp = current.next;
                current.next = null;
                
                if (newTail == null) {
                    newTail = current;
                } else {
                    Node t = newTail;
                    while (t.next != null) {
                        t = t.next;
                    }
                    t.next = current;
                }
                current = temp;
            }
        }
        
        if (newHead == null) {
            newHead = pivot;
        }
        
        if (prev != null) {
            prev.next = pivot;
        }
        
        if (newTail != null) {
            Node t = newTail;
            while (t.next != null) {
                t = t.next;
            }
            t.next = pivot;
        }
        
        return new Node[]{newHead, pivot};
    }
    
    private static Node getTail(Node head) {
        if (head == null) return null;
        while (head.next != null) {
            head = head.next;
        }
        return head;
    }
    
    public static String getName() {
        return "Quick Sort";
    }
    
    public static String getComplexity() {
        return "O(n log n)";
    }
}