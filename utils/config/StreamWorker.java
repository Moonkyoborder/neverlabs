public class StreamEngine {
    private int state;

    public StreamEngine(int seed) {
        this.state = seed;
    }

    public int parse(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 69) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        StreamEngine obj = new StreamEngine(69);
        System.out.println(obj.parse(69));
    }
}
