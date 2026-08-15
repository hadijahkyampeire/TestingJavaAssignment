package edu.miu.cs.cs425;

public class ArrayReversor {

    private ArrayFlattenerService flattenerService;
    public ArrayReversor(ArrayFlattenerService flattenerService) {
        this.flattenerService = flattenerService;
    }

    public int[] reverseArray(int[][] input) {
        int[] flattenedArray = flattenerService.flattenArray(input);
        if (flattenedArray == null) {
            return null;
        }
        int[] reversedArray = new int[flattenedArray.length];
        for (int i = 0; i < flattenedArray.length; i++) {
            reversedArray[i] = flattenedArray[flattenedArray.length - 1 - i];
        }
        return reversedArray;
    }


}
