public class RemoteController {
    private int state;

    public RemoteController(int seed) {
        this.state = seed;
    }

    public int handle(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 81) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        RemoteController obj = new RemoteController(81);
        System.out.println(obj.handle(81));
    }
}
