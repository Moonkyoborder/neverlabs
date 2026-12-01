public class HybridBuffer {
    private int state;

    public HybridBuffer(int seed) {
        this.state = seed;
    }

    public int parse(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 25) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        HybridBuffer obj = new HybridBuffer(25);
        System.out.println(obj.parse(25));
    }
}
