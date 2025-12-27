package org.example;
import java.util.Arrays;

public class Main {

    public static class GenericSorter {
        public static <T extends Comparable<T>> void sortArray(T[] array) {
            for (int i = 0; i < array.length - 1; i++) {
                for (int j = i + 1; j < array.length; j++) {
                    if (array[i].compareTo(array[j]) > 0) {
                        T temp = array[i];
                        array[i] = array[j];
                        array[j] = temp;
                    }
                }
            }
        }


        public static void main(String[] args) {
            Integer[] ints = {5, 12, 9, 1, 7, 23};
            Double[] doubles = {2.54, 7.34, 12.323, 34.097};
            Character[] chars = {'b', 'd', 'c', 'a'};
            String[] strings = {"стул", "стол", "карандаш"};


            sortArray(ints);
            sortArray(doubles);
            sortArray(chars);
            sortArray(strings);

            System.out.println("Отсортированные массивы:");
            System.out.println(Arrays.toString(ints));
            System.out.println(Arrays.toString(doubles));
            System.out.println(Arrays.toString(chars));
            System.out.println(Arrays.toString(strings));
        }
    }
}