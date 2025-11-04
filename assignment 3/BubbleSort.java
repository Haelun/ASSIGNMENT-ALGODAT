public class BubbleSort {
    public static void sort(LinkedList list) {
        if (list.head == null) return;
        
        boolean swapped;
        do {
            swapped = false;
            Node current = list.head;
            
            while (current != null && current.next != null) {
                if (current.data > current.next.data) {
                    int temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
    
    public static String getName() {
        return "Bubble Sort";
    }
    
    public static String getComplexity() {
        return "O(n²)";
    }
}