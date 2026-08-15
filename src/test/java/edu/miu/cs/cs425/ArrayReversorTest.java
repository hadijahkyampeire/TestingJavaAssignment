package edu.miu.cs.cs425;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

public class ArrayReversorTest {

    @Test
    void testReverseArrayWithValidInput() {
        // Arrange
        ArrayFlattenerService mockService = mock(ArrayFlattenerService.class);
        ArrayReversor reversor = new ArrayReversor(mockService);

        int[][] input = {
                {1, 3},
                {0},
                {4, 5, 9}
        };

        int[] flattenedArray = {1, 3, 0, 4, 5, 9};
        int[] expectedOutput = {9, 5, 4, 0, 3, 1};

        when(mockService.flattenArray(input))
                .thenReturn(flattenedArray);

        // Act
        int[] actualOutput = reversor.reverseArray(input);

        // assert
        assertArrayEquals(expectedOutput, actualOutput);

        //verify
        verify(mockService).flattenArray(input);
    }

    @Test
    void testReverseArrayWithNullInput() {
        // Arrange
        ArrayFlattenerService mockService = mock(ArrayFlattenerService.class);
        ArrayReversor reversor = new ArrayReversor(mockService);

        int[][] input = null;

        when(mockService.flattenArray(input))
                .thenReturn(null);

        // Act
        int[] actualOutput = reversor.reverseArray(input);

        // assert
        assertNull(actualOutput);

        //verify
        verify(mockService).flattenArray(input);
    }

}
