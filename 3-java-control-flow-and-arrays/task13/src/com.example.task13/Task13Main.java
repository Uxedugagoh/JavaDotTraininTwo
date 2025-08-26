package com.example.task13;

public class Task13Main {
    public static void main(String[] args) {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:
        /*
        int[] arr = {9, 1100, 7, 8};
        removeMoreThen1000(arr);
        System.out.println(java.util.Arrays.toString(arr));
         */
    }

    static int[] removeMoreThen1000(int[] arr) {
        if (arr == null || arr.length == 0) {
            return arr;
        }

        int[] finalArray = new int[arr.length];
        int finalIndex = 0;
        for (int j : arr) {
            if (j <= 1000) {
                finalArray[finalIndex++] = j;
            }
        }
        int[] ultraLastArray = new int[finalIndex];
        System.arraycopy(finalArray, 0, ultraLastArray, 0, finalIndex);
        return ultraLastArray;
    }

}