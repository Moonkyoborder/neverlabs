public class RemoteParser {
    private int state;

    public RemoteParser(int seed) {
        this.state = seed;
    }

    public int encode(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 86) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        RemoteParser obj = new RemoteParser(86);
        System.out.println(obj.encode(86));
    }
}
