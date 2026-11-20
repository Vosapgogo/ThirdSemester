package tutorials.unitTestingWithJUnit.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tutorials.unitTestingWithJUnit.Matrix;

import static org.junit.jupiter.api.Assertions.*;

public class MatrixTest {
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 5})
    void testIsSquareTrue(int size) {
        int[][] data = new int[size][size];
        Matrix m = new Matrix(data);
        assertTrue(m.isSquare());
    }

    @Test
    public void testTranspose() {
        Matrix m1 = new Matrix(new int[][]{{1, 2, 3}, {4, 5, 6}});
        Matrix want = new Matrix(new int[][]{{1, 4}, {2, 5}, {3, 6}});

        assertArrayEquals(want.getData(), m1.transpose().getData());
    }

    @Test
    public void testAdditionDimensionMismatch() {
        Matrix m1 = new Matrix(new int[][]{{1, 2}});
        Matrix m2 = new Matrix(new int[][]{{1, 2, 3}});

        assertThrows(IllegalArgumentException.class, () -> m1.add(m2));
    }

    @Test
    public void testMultiplicationDimensionMismatch() {
        Matrix m1 = new Matrix(new int[][]{{1, 2}});
        Matrix m2 = new Matrix(new int[][]{{1, 2}});

        assertThrows(IllegalArgumentException.class, () -> m1.multiply(m2));

    }

    @Test
    public void testAddition() {
        Matrix m1 = new Matrix(new int[][]{{1, 2}, {3, 4}});
        Matrix m2 = new Matrix(new int[][]{{5, 6}, {7, 8}});
        Matrix want = new Matrix(new int[][]{{6, 8}, {10, 12}});

        assertArrayEquals(want.getData(), m1.add(m2).getData());
    }

    @Test
    public void testMultiplication() {
        Matrix m1 = new Matrix(new int[][]{{1, 2}, {3, 4}});
        Matrix m2 = new Matrix(new int[][]{{5, 6}, {7, 8}});
        Matrix want = new Matrix(new int[][]{{19, 22}, {43, 50}});

        assertArrayEquals(want.getData(), m1.multiply(m2).getData());
    }
}
