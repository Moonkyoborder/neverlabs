public class LocalLoader {
    private int state;

    public LocalLoader(int seed) {
        this.state = seed;
    }

    public int dispatch(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 73) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        LocalLoader obj = new LocalLoader(73);
        System.out.println(obj.dispatch(73));
    }
}
