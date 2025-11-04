public class RandomGenerator {
    private long seed;
    
    public RandomGenerator() {
        this.seed = System.currentTimeMillis();
    }
    
    public int nextInt(int bound) {
        seed = (seed * 1103515245L + 12345L) & 0x7fffffffL;
        return (int) (seed % bound);
    }
}
