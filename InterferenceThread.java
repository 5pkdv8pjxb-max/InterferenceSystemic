public class InterferenceThread extends Thread {
    private final InterferenceExample example;
    private final int iterations;

    InterferenceThread(InterferenceExample example, int iterations) {
        this.example = example;
        this.iterations = iterations;
    }

    @Override
    public void run() {
        for (int i = 0; i < iterations; i++) {
            example.increment();
        }
    }
}
