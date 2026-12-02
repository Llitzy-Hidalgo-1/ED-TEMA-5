
package com.litzysystems.mainordenamiento.clase;

import java.util.List;
import java.util.function.Consumer;

public class QuickSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        log.accept("INICIANDO QUICKSORT");
        log.accept("Datos originales: " + numbers);

        quickSort(numbers, 0, numbers.size() - 1, log);

        log.accept("QUICKSORT FINALIZADO");
        log.accept("Resultado: " + numbers);
    }

    private static void quickSort(
            List<Integer> numbers,
            int low,
            int high,
            Consumer<String> log) {

        if (low < high) {

            int pivotIndex = partition(numbers, low, high, log);

            log.accept("Pivote ubicado en posición: " + pivotIndex);
            log.accept("Estado actual: " + numbers);

            quickSort(numbers, low, pivotIndex - 1, log);
            quickSort(numbers, pivotIndex + 1, high, log);
        }
    }

    private static int partition(
            List<Integer> numbers,
            int low,
            int high,
            Consumer<String> log) {

        int pivot = numbers.get(high);
        int i = low - 1;

        log.accept("Pivote seleccionado: " + pivot);

        for (int j = low; j < high; j++) {

            if (numbers.get(j) <= pivot) {

                i++;

                int temporary = numbers.get(i);

                numbers.set(i, numbers.get(j));
                numbers.set(j, temporary);

                log.accept("Intercambio: " + numbers);
            }
        }

        int temporary = numbers.get(i + 1);

        numbers.set(i + 1, numbers.get(high));
        numbers.set(high, temporary);

        return i + 1;
    }
}
