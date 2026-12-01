package tutorials.threadStartUpLatency;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws InterruptedException, FileNotFoundException {
        final int WARMUP = 5000;
        final int N = 25000;

        for (int i = 0; i < WARMUP; i++) {
            measureExt();
            measureRun();
        }

        long[] extTimes = new long[N];
        long[] runTimes = new long[N];

        for (int i = 0; i < N; i++) {
            try {
                extTimes[i] = measureExt();
                runTimes[i] = measureRun();
            } catch (InterruptedException e) {
                i -= 1;
            }
        }

        System.out.printf("Average time for measureExt: %.2f \n", averageTime(extTimes));
        System.out.printf("Median for measureExt: %.2f \n", median(extTimes));

        System.out.printf("Average time for measureRun: %.2f \n", averageTime(runTimes));
        System.out.printf("Median for measureRun: %.2f \n", median(runTimes));

        saveToCsv(extTimes, runTimes, "results_" + N + ".csv");
    }

    public static long measureExt() throws InterruptedException {
        ExtThread extThread = new ExtThread();
        extThread.start();
        extThread.join();
        return extThread.getTime();
    }

    public static long measureRun() throws InterruptedException {
        RunTask runTask = new RunTask();
        Thread thread = new Thread(runTask);
        thread.start();
        thread.join();
        return runTask.getTime();
    }

    public static double averageTime(long[] array) {
        long sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return (double)sum/array.length;
    }

    public static double median(long[] array) {
        long[] sorted = array.clone();
        Arrays.sort(sorted);

        double middle = (sorted.length - 1) / 2.0;
        if (sorted.length % 2 == 0) {
            return (double)(sorted[(int) (middle + 0.5)] + sorted[(int) (middle - 0.5)]) / 2;
        } else {
            return sorted[(int)middle];
        }
    }

    public static void saveToCsv(long[] extTimes, long[] runTimes, String fileName) throws FileNotFoundException {
        try (PrintWriter writer = new PrintWriter(fileName)) {
            writer.println("ExtThread (ns);RunTask (ns)");
            for (int i = 0; i < extTimes.length; i++) {
                writer.println(extTimes[i] + ";" + runTimes[i]);
            }
        }
        System.out.println("Saved to: " + new File(fileName).getAbsolutePath());
    }
}
