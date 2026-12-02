
package com.litzysystems.mainordenamiento.clase;

import java.util.List;
import java.util.function.Consumer;

public class RadixSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        log.accept("INICIANDO RADIX SORT");
        log.accept("Datos originales: " + numbers);

        int size = numbers.size();

        if (size <= 1) {
            log.accept("No se necesitan pasadas.");
            return;
        }

        int[] array = new int[size];
        int[] temporary = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = numbers.get(i);
        }

        for (int shift = 0; shift < 32; shift += 8) {

            int[] count = new int[256];

            for (int number : array) {

                int key = number ^ Integer.MIN_VALUE;
                int digit = (key >>> shift) & 255;

                count[digit]++;
            }

            for (int i = 1; i < 256; i++) {
                count[i] += count[i - 1];
            }

            for (int i = size - 1; i >= 0; i--) {

                int key = array[i] ^ Integer.MIN_VALUE;
                int digit = (key >>> shift) & 255;

                temporary[--count[digit]] = array[i];
            }

            System.arraycopy(temporary, 0, array, 0, size);

            log.accept("Pasada " + (shift / 8 + 1)
                    + ": " + java.util.Arrays.toString(array));
        }

        numbers.clear();

        for (int number : array) {
            numbers.add(number);
        }

        log.accept("RADIX SORT FINALIZADO");
        log.accept("Resultado: " + numbers);
    }
}
