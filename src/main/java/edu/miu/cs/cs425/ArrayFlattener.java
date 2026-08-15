package edu.miu.cs.cs425;

public class ArrayFlattener {

    public int[] flattenArray(int[][] input) {
        // implement this method to flatten a 2D array into a 1D array
        if (input == null) {
            return null;
        }

        int totalLength = 0;
        for (int[] row : input) {
            totalLength += row.length;
        }
        int[] result = new int[totalLength];
        int index = 0;
        for (int[] row : input) {
            for (int value : row) {
                result[index++] = value;
            }
        }
        return result;
    }
}
