package com.example.dsa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Tuple implements Comparable<Tuple>{
    int a, b;

    Tuple(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public String toString() {
        return "a = " + a + ", b =" + b;
    }

    @Override
    public int compareTo(Tuple other) {
        if (this.b != other.b) {
            return this.b - other.b;
        } else {
            return this.a - other.a;
        }
    }
}

class Tuple2 {
    int a, b;

    Tuple2(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public String toString() {
        return "a = " + a + ", b =" + b;
    }
}

public class ArrayIntro {

    public static void main(String[] args) {
        Tuple2[] arr = new Tuple2[5];
        arr[0] = new Tuple2(10, 11);
        arr[1] = new Tuple2(13, 13);
        arr[2] = new Tuple2(1, 10);
        arr[3] = new Tuple2(10, 13);
        arr[4] = new Tuple2(10, 19);

        Arrays.sort(arr, (o1,o2) -> {
                if (o1.b != o2.b) {
                    return o1.b - o2.b;
                } else {
                    return o1.a - o2.a;
                }
            }
        );

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }


    }

    void comparable() {
        Tuple[] arr = new Tuple[5];
        arr[0] = new Tuple(10, 11);
        arr[1] = new Tuple(13, 13);
        arr[2] = new Tuple(1, 10);
        arr[3] = new Tuple(10, 13);
        arr[4] = new Tuple(10, 19);

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    void help() {

        int[] arr = {56, 12, 36, 92, 10, 101, 2};
        Arrays.sort(arr);
        // Arrays.sort(arr, 0, 3) only sort for specific range
        System.out.println(Arrays.toString(arr));

        int searchValue = 92;
        //int searchIndex = Arrays.binarySearch(arr, searchValue);
        int searchIndex = Arrays.binarySearch(arr,  3, 6, searchValue);
        System.out.println(searchIndex);
        int[] numbers = {5, 2, 8, 1, 3};

        // Array print karna
        System.out.println(Arrays.toString(numbers));

        // Sort karna
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));

        // Search karna
        int index = Arrays.binarySearch(numbers, 5);
        System.out.println("5 ka index: " + index);

        // Fill karna
        int[] values = new int[5];
        Arrays.fill(values, 10);
        System.out.println(Arrays.toString(values));

        // Copy banana
        int[] copiedArray = Arrays.copyOf(numbers, numbers.length);
        System.out.println(Arrays.toString(copiedArray));

        // Array ko List mein convert karna
        Integer[] numbersArray = {5, 2, 8, 1, 3};
        List<Integer> list = Arrays.asList(numbersArray);
        System.out.println(list);
    }
}
