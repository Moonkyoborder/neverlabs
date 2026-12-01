public class BatchWorker {
    private int state;

    public BatchWorker(int seed) {
        this.state = seed;
    }

    public int resolve(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 57) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        BatchWorker obj = new BatchWorker(57);
        System.out.println(obj.resolve(57));
    }
}
