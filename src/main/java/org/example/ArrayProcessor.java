package org.example;

class ArrayProcessor {

    public static int calculateSum(String[][] arr) throws MyArraySizeException, MyArrayDataException {
        final int REQUIRED_SIZE = 4;

        if (arr.length != REQUIRED_SIZE) {
            throw new MyArraySizeException("Неверный размер массива. Ожидалось " + REQUIRED_SIZE + " строк, получено " + arr.length);
        }

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != REQUIRED_SIZE) {
                throw new MyArraySizeException("Неверный размер массива в строке " + i + ". Ожидалось " + REQUIRED_SIZE + " столбцов, получено " + arr[i].length);
            }
            for (int j = 0; j < arr[i].length; j++) {
                try {
                    sum += Integer.parseInt(arr[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j);
                }
            }
        }
        return sum;
    }
}
