
package com.litzysystems.mainordenamiento.clase;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class NaturalMergeSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        log.accept("INICIANDO MEZCLA NATURAL");
        log.accept("Datos originales: " + numbers);

        int size = numbers.size();

        if (size <= 1) {
            log.accept("No se necesitan mezclas.");
            return;
        }

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = numbers.get(i);
        }

        int pass = 1;

        while (true) {

            List<Integer> boundaries = new ArrayList<>();

            boundaries.add(0);

            for (int i = 1; i < size; i++) {

                if (array[i - 1] > array[i]) {
                    boundaries.add(i);
                }
            }

            boundaries.add(size);

            int runCount = boundaries.size() - 1;

            log.accept("Pasada " + pass);
            log.accept("Secuencias encontradas: " + runCount);

            if (runCount <= 1) {
                break;
            }

            int[] temporary = new int[size];

            for (int i = 0; i < runCount; i += 2) {

                int start = boundaries.get(i);
                int middle = boundaries.get(i + 1);

                if (i + 1 < runCount) {

                    int end = boundaries.get(i + 2);

                    merge(array, temporary, start, middle, end);

                } else {

                    int end = middle;

                    System.arraycopy(
                            array,
                            start,
                            temporary,
                            start,
                            end - start
                    );
                }
            }

            array = temporary;

            log.accept("Resultado de la mezcla: "
                    + java.util.Arrays.toString(array));

            pass++;
        }

        numbers.clear();

        for (int number : array) {
            numbers.add(number);
        }

        log.accept("MEZCLA NATURAL FINALIZADA");
        log.accept("Resultado: " + numbers);
    }

    private static void merge(
            int[] array,
            int[] temporary,
            int start,
            int middle,
            int end) {

        int left = start;
        int right = middle;
        int position = start;

        while (left < middle && right < end) {

            if (array[left] <= array[right]) {
                temporary[position++] = array[left++];
            } else {
                temporary[position++] = array[right++];
            }
        }

        while (left < middle) {
            temporary[position++] = array[left++];
        }

        while (right < end) {
            temporary[position++] = array[right++];
        }
    }
}
