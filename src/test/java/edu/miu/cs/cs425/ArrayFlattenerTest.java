package edu.miu.cs.cs425;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ArrayFlattenerTest {

    @Test
    void testArrayWithValidInput() {
        // Arrange
        ArrayFlattener arrayFlattener = new ArrayFlattener();

        int[][] input = {{1, 2}, {3, 4}, {5, 6}};

        int[] expectedOutput = {1, 2, 3, 4, 5, 6};

        // Act
        int[] actualOutput = arrayFlattener.flattenArray(input);

        // Assert
        assertArrayEquals(expectedOutput, actualOutput);
    }

    @Test
    void testArrayWithNullInput() {
        // Arrange
        ArrayFlattener arrayFlattener = new ArrayFlattener();

        int[][] input = null;

        // Act
        int[] actualOutput = arrayFlattener.flattenArray(input);

        // Assert
        assertNull(actualOutput);
    }
}
