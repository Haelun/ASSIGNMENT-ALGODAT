public class SortingExperiment {
    
    private static final int ITERATIONS = 5;
    
    public static void main(String[] args) {
        printHeader();
        
        int[] dataSizes = {100, 500, 1000, 2000, 3000, 5000, 7500, 10000};
        
        ResultList results = new ResultList(dataSizes.length);
        
        printTableHeader();
        
        for (int i = 0; i < dataSizes.length; i++) {
            int size = dataSizes[i];
            ExperimentResult result = runExperiment(size);
            result.printRow();
            results.add(result);
        }
        
        printTableFooter();
        printAnalysis();
        printConclusion(results);
    }
    
    private static ExperimentResult runExperiment(int size) {
        long totalBubbleTime = 0;
        long totalQuickTime = 0;
        
        for (int i = 0; i < ITERATIONS; i++) {
            LinkedList testData = SortingUtil.generateRandomList(size);
            
            long bubbleTime = SortingUtil.measureBubbleSortTime(testData);
            totalBubbleTime += bubbleTime;
            
            long quickTime = SortingUtil.measureQuickSortTime(testData);
            totalQuickTime += quickTime;
        }
        
        double avgBubbleTime = SortingUtil.nanosToMillis(totalBubbleTime / ITERATIONS);
        double avgQuickTime = SortingUtil.nanosToMillis(totalQuickTime / ITERATIONS);
        double speedFactor = avgBubbleTime / avgQuickTime;
        
        return new ExperimentResult(size, avgBubbleTime, avgQuickTime, speedFactor);
    }
    
    private static void printHeader() {
        System.out.println("=======================================================");
        System.out.println("   SORTING ALGORITHM PERFORMANCE COMPARISON");
        System.out.println("   Using Linked List Data Structure");
        System.out.println("   " + BubbleSort.getName() + " vs " + QuickSort.getName());
        System.out.println("   NO IMPORTS - Pure Java Implementation");
        System.out.println("=======================================================\n");
    }
    
    private static void printTableHeader() {
        System.out.printf("%-12s %-20s %-20s %-15s\n", 
                         "Data Size", "Bubble Sort (ms)", "Quick Sort (ms)", "Speed Factor");
        System.out.println("------------------------------------------------------------------------");
    }
    
    private static void printTableFooter() {
        System.out.println("------------------------------------------------------------------------");
    }
    
    private static void printAnalysis() {
        System.out.println("\nANALYSIS:");
        System.out.println("• " + BubbleSort.getName() + ": " + BubbleSort.getComplexity() + " time complexity");
        System.out.println("  - Simple algorithm but inefficient for large datasets");
        System.out.println("  - Performance degrades quadratically as data size increases");
        System.out.println("  - Works by repeatedly swapping adjacent elements");
        System.out.println("\n• " + QuickSort.getName() + ": " + QuickSort.getComplexity() + " average time complexity");
        System.out.println("  - Divide-and-conquer algorithm, much more efficient");
        System.out.println("  - Maintains good performance even with large datasets");
        System.out.println("  - Uses partitioning around a pivot element");
        System.out.println("\nIMPLEMENTATION DETAILS:");
        System.out.println("  - Data Structure: Custom Linked List");
        System.out.println("  - Random Number Generator: Linear Congruential Generator (LCG)");
        System.out.println("  - NO IMPORTS - All functionality implemented from scratch");
        System.out.println("  - Each test run " + ITERATIONS + " times and averaged for accuracy");
    }
    
    private static void printConclusion(ResultList results) {
        System.out.println("\nCONCLUSION:");
        System.out.println("Quick Sort is significantly faster than Bubble Sort,");
        System.out.println("especially as the data size increases. The performance");
        System.out.println("difference becomes more dramatic with larger datasets.");
        
        if (results.size() > 0) {
            ExperimentResult firstResult = results.get(0);
            ExperimentResult lastResult = results.get(results.size() - 1);
            
            System.out.println("\nFor " + firstResult.getDataSize() + " elements:");
            System.out.printf("  Quick Sort is %.1fx faster\n", firstResult.getSpeedFactor());
            
            System.out.println("\nFor " + lastResult.getDataSize() + " elements:");
            System.out.printf("  Quick Sort is %.1fx faster\n", lastResult.getSpeedFactor());
        }
        
        System.out.println("\n=======================================================");
    }
}