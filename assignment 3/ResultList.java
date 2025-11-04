public class ResultList {
    private ExperimentResult[] results;
    private int count;
    
    public ResultList(int capacity) {
        results = new ExperimentResult[capacity];
        count = 0;
    }
    
    public void add(ExperimentResult result) {
        if (count < results.length) {
            results[count++] = result;
        }
    }
    
    public ExperimentResult get(int index) {
        if (index >= 0 && index < count) {
            return results[index];
        }
        return null;
    }
    
    public int size() {
        return count;
    }
}