public class ExperimentResult {
    private int dataSize;
    private double bubbleSortTime;
    private double quickSortTime;
    private double speedFactor;
    
    public ExperimentResult(int dataSize, double bubbleSortTime, 
                           double quickSortTime, double speedFactor) {
        this.dataSize = dataSize;
        this.bubbleSortTime = bubbleSortTime;
        this.quickSortTime = quickSortTime;
        this.speedFactor = speedFactor;
    }
    
    public int getDataSize() {
        return dataSize;
    }
    
    public double getBubbleSortTime() {
        return bubbleSortTime;
    }
    
    public double getQuickSortTime() {
        return quickSortTime;
    }
    
    public double getSpeedFactor() {
        return speedFactor;
    }
    
    public void printRow() {
        System.out.printf("%-12d %-20.3f %-20.3f %-15.1fx\n", 
                         dataSize, bubbleSortTime, quickSortTime, speedFactor);
    }
}