package tutorials.unitTestingWithJUnit.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tutorials.unitTestingWithJUnit.Cplx;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CplxTest {
    // When we change to static it fails because:
    // - one test changes it,
    // - other tests running after it see the already-modified value instead of the original (2, 3).
    // This causing failures like testToString breaking if it runs after testAddAss.
    private static Cplx cplx = new Cplx(2, 3);

    @Test
    public void compareCplxArr() {
        assertArrayEquals(new double[]{2,3}, cplx.getCplxArr());
    }

    @Test
    public void testToString() {
        assertEquals("2.0 + 3.0i", cplx.toString());
    }

    @Test
    public void testAddAss() {
        cplx.addAss(new Cplx(1, 1));
        assertEquals(new Cplx(3, 4), cplx);
    }

    @Test
    public void testSubAss() {
        cplx.subAss(new Cplx(1, 1));
        assertEquals(new Cplx(1, 2), cplx);
    }

    // It helps to resolve the problem because:
    // - before each test it recreates cplx.
    // So no test affects another anymore.
    @BeforeEach
    public void setup() {
        cplx = new Cplx(2, 3);
    }
}
