package tutorials.unitTestingWithJUnit.tests;

import tutorials.unitTestingWithJUnit.Main;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.TimeUnit;

public class MainTest {

    @Test
    public void simpleTest() {
        int[] first = Main.generateTestArray();
        for (int i = 0; i < 5; i++) {
            assertArrayEquals(first, Main.generateTestArray());
        }
    }

    @RepeatedTest(10)
    public void simpleTestR() {
        int[] first = Main.generateTestArray();
        assertArrayEquals(first, Main.generateTestArray());
    }

    @Test
    public void manualPerfTest() {
        int[] arr = Main.generateTestArray();
        long start = System.nanoTime();
        Main.bogoSort(arr);
        long elapsed = System.nanoTime() - start;
        System.out.println("bogoSort: " + elapsed/1000000 + "ms");
        assertTrue(elapsed >= 0);
    }

    @RepeatedTest(10)
    @Tag("performance")
    public void autoPerfTest() {
        int[] first = Main.generateTestArray();
        assertArrayEquals(first, Main.generateTestArray());
    }

    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    public void finalTest() {
        Main.bogoSort(Main.generateTestArray());
    }
}
