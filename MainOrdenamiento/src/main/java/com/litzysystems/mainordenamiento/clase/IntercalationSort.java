
package com.litzysystems.mainordenamiento.clase;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class IntercalationSort {

    public static void sort(List<Integer> numbers, Consumer<String> log) {

        log.accept("INICIANDO INTERCALACION");
        log.accept("Datos originales: " + numbers);

        List<Integer> result = mergeSort(numbers, log);

        numbers.clear();
        numbers.addAll(result);

        log.accept("INTERCALACION FINALIZADA");
        log.accept("Resultado: " + numbers);
    }

    private static List<Integer> mergeSort(
            List<Integer> numbers,
            Consumer<String> log) {

        if (numbers.size() <= 1) {
            return new ArrayList<>(numbers);
        }

        int middle = numbers.size() / 2;

        List<Integer> left = new ArrayList<>(
                numbers.subList(0, middle)
        );

        List<Integer> right = new ArrayList<>(
                numbers.subList(middle, numbers.size())
        );

        log.accept("Dividiendo: " + numbers);
        log.accept("Parte izquierda: " + left);
        log.accept("Parte derecha: " + right);

        left = mergeSort(left, log);
        right = mergeSort(right, log);

        return merge(left, right, log);
    }

    private static List<Integer> merge(
            List<Integer> left,
            List<Integer> right,
            Consumer<String> log) {

        List<Integer> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {

            if (left.get(i) <= right.get(j)) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        log.accept("Intercalando partes: " + result);

        return result;
    }
}
