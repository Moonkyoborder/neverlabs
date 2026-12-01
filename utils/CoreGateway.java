public class SimpleFactory {
    private int state;

    public SimpleFactory(int seed) {
        this.state = seed;
    }

    public int dispatch(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 67) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        SimpleFactory obj = new SimpleFactory(67);
        System.out.println(obj.dispatch(67));
    }
}
