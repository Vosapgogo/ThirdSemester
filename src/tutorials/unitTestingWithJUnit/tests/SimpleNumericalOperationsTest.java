package tutorials.unitTestingWithJUnit.tests;

import org.junit.jupiter.api.Test;
import tutorials.unitTestingWithJUnit.SimpleNumericalOperations;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimpleNumericalOperationsTest {
    @Test
    public void testAddition(){
        SimpleNumericalOperations ops = new SimpleNumericalOperations();
        assertEquals(3, ops.add(2, 1));
    }

    @Test
    public void testPosNeg() {
        SimpleNumericalOperations ops = new SimpleNumericalOperations();
        assertAll(
                () -> assertTrue(ops.isPositive(3)),
                () -> assertFalse(ops.isPositive(-3)),
                () -> assertFalse(ops.isPositive(0)),
                () -> assertTrue(ops.isNegative(-3)),
                () -> assertFalse(ops.isNegative(3)),
                () -> assertFalse(ops.isNegative(0))
        );
    }
}
