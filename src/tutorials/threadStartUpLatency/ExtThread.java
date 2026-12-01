package tutorials.threadStartUpLatency;

public class ExtThread extends Thread {
    long objCreationTime;
    long firstInstruction;

    public ExtThread() {
        objCreationTime = System.nanoTime();
    }

    @Override
    public void run() {
        firstInstruction = System.nanoTime();
    }

    public long getTime() {
        return firstInstruction - objCreationTime;
    }
}