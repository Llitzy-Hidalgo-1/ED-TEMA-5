
package com.litzysystems.mainordenamiento.clase;

import java.util.List;
import java.util.function.Consumer;

public class BubbleSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        int size = numbers.size();

        log.accept("INICIANDO METODO BURBUJA");
        log.accept("Datos originales: " + numbers);

        for (int i = 0; i < size - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < size - i - 1; j++) {

                log.accept("Comparando " + numbers.get(j)
                        + " con " + numbers.get(j + 1));

                if (numbers.get(j) > numbers.get(j + 1)) {

                    int temporary = numbers.get(j);

                    numbers.set(j, numbers.get(j + 1));
                    numbers.set(j + 1, temporary);

                    swapped = true;

                    log.accept("Intercambio realizado: " + numbers);
                }
            }

            log.accept("Pasada " + (i + 1) + ": " + numbers);

            if (!swapped) {
                break;
            }
        }

        log.accept("BURBUJA FINALIZADO");
        log.accept("Resultado: " + numbers);
    }
}
