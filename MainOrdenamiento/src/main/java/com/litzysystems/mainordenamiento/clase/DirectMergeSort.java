
package com.litzysystems.mainordenamiento.clase;

import java.util.List;
import java.util.function.Consumer;

public class DirectMergeSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        log.accept("INICIANDO MEZCLA DIRECTA");
        log.accept("Datos originales: " + numbers);

        int size = numbers.size();

        if (size <= 1) {
            return;
        }

        int[] array = new int[size];
        int[] temporary = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = numbers.get(i);
        }

        for (int width = 1; width < size; width *= 2) {

            for (int start = 0; start < size; start += 2 * width) {

                int middle = Math.min(start + width, size);
                int end = Math.min(start + 2 * width, size);

                int i = start;
                int j = middle;
                int k = start;

                while (i < middle && j < end) {

                    if (array[i] <= array[j]) {
                        temporary[k++] = array[i++];
                    } else {
                        temporary[k++] = array[j++];
                    }
                }

                while (i < middle) {
                    temporary[k++] = array[i++];
                }

                while (j < end) {
                    temporary[k++] = array[j++];
                }
            }

            System.arraycopy(temporary, 0, array, 0, size);

            log.accept("Ancho de mezcla: " + width);
            log.accept("Estado actual: "
                    + java.util.Arrays.toString(array));

            if (width > size / 2) {
                break;
            }
        }

        numbers.clear();

        for (int number : array) {
            numbers.add(number);
        }

        log.accept("MEZCLA DIRECTA FINALIZADA");
        log.accept("Resultado: " + numbers);
    }
}
