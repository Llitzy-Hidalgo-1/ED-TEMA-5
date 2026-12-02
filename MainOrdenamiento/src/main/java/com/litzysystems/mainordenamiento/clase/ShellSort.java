
package com.litzysystems.mainordenamiento.clase;

import java.util.List;
import java.util.function.Consumer;

public class ShellSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        log.accept("INICIANDO SHELL SORT");
        log.accept("Datos originales: " + numbers);

        int size = numbers.size();

        for (int gap = size / 2; gap > 0; gap /= 2) {

            log.accept("Tamaño del salto: " + gap);

            for (int i = gap; i < size; i++) {

                int temporary = numbers.get(i);
                int j = i;

                while (j >= gap &&
                        numbers.get(j - gap) > temporary) {

                    numbers.set(j, numbers.get(j - gap));
                    j -= gap;
                }

                numbers.set(j, temporary);
            }

            log.accept("Estado actual: " + numbers);
        }

        log.accept("SHELL SORT FINALIZADO");
        log.accept("Resultado: " + numbers);
    }
}
