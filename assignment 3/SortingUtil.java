public class SortingUtil {
    public static LinkedList generateRandomList(int size) {
        RandomGenerator random = new RandomGenerator();
        LinkedList list = new LinkedList();
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(10000));
        }
        return list;
    }
    
    public static long measureBubbleSortTime(LinkedList list) {
        LinkedList listCopy = list.copy();
        long startTime = System.nanoTime();
        BubbleSort.sort(listCopy);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
    
    public static long measureQuickSortTime(LinkedList list) {
        LinkedList listCopy = list.copy();
        long startTime = System.nanoTime();
        QuickSort.sort(listCopy);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
    
    public static double nanosToMillis(long nanos) {
        return nanos / 1_000_000.0;
    }
}