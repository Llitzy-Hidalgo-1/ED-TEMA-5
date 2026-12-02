
package com.litzysystems.mainordenamiento.controller;

import com.litzysystems.mainordenamiento.clase.BubbleSort;
import com.litzysystems.mainordenamiento.clase.QuickSort;
import com.litzysystems.mainordenamiento.clase.RadixSort;
import com.litzysystems.mainordenamiento.clase.ShellSort;
import com.litzysystems.mainordenamiento.clase.IntercalationSort;
import com.litzysystems.mainordenamiento.clase.DirectMergeSort;
import com.litzysystems.mainordenamiento.clase.NaturalMergeSort;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class MainController {

    @FXML
    private TextField numberField;

    @FXML
    private ComboBox<Integer> quantityComboBox;

    @FXML
    private TextArea memoryArea;

    @FXML
    private TextArea procedureArea;

    @FXML
    private TextField timeField;

    @FXML
    private TextArea messagesArea;

    @FXML
    private TextField countField;

    @FXML
    private TextArea resultArea;

    private final List<Integer> numbers = new ArrayList<>();
    private final Random random = new Random();

    @FXML
    public void initialize() {

        quantityComboBox.getItems().setAll(
                10, 20, 30, 40, 50, 75, 100
        );

        quantityComboBox.setValue(10);

        updateMemory();
        updateCount();

        timeField.setText("0 ms");
        messagesArea.setText("Esperando ejecución...");
        procedureArea.clear();
        resultArea.clear();
    }

    // AGREGAR NUMERO MANUALMENTE
    @FXML
    private void handleAdd() {

        try {
            String input = numberField.getText().trim();

            if (input.isEmpty()) {
                showMessage("Escribe un número.");
                return;
            }

            int number = Integer.parseInt(input);

            numbers.add(number);

            updateMemory();
            updateCount();

            numberField.clear();

            messagesArea.setText(
                    "Número agregado correctamente: " + number
            );

        } catch (NumberFormatException e) {
            showMessage("Ingresa solamente números enteros.");
        }
    }

    // GENERAR NUMEROS ALEATORIOS
    @FXML
    private void handleGenerate() {

        Integer quantity = quantityComboBox.getValue();

        if (quantity == null) {
            showMessage("Selecciona una cantidad de números.");
            return;
        }

        numbers.clear();

        for (int i = 0; i < quantity; i++) {
            int number = random.nextInt(100) + 1;
            numbers.add(number);
        }

        updateMemory();
        updateCount();

        procedureArea.clear();
        resultArea.clear();

        timeField.setText("0 ms");

        messagesArea.setText(
                quantity + " números aleatorios generados correctamente."
        );
    }

    // ACTUALIZAR NUMEROS EN MEMORIA
    private void updateMemory() {
        memoryArea.setText(numbers.toString());
    }

    // ACTUALIZAR CANTIDAD DE DATOS
    private void updateCount() {
        countField.setText(String.valueOf(numbers.size()));
    }

    // MOSTRAR MENSAJES
    private void showMessage(String message) {
        messagesArea.setText(message);
    }

    // EJECUTAR METODOS DE ORDENAMIENTO
    private void executeSort(
            String methodName,
            Consumer<List<Integer>> sortingMethod) {

        if (numbers.isEmpty()) {
            showMessage(
                    "Primero agrega números o genera datos aleatorios."
            );
            return;
        }

        List<Integer> result = new ArrayList<>(numbers);

        procedureArea.clear();
        resultArea.clear();

        procedureArea.appendText(
                "====================================\n"
        );

        procedureArea.appendText(
                "METODO: " + methodName + "\n"
        );

        procedureArea.appendText(
                "====================================\n\n"
        );

        long startTime = System.nanoTime();

        try {

            sortingMethod.accept(result);

            long endTime = System.nanoTime();

            double elapsedTime =
                    (endTime - startTime) / 1_000_000.0;

            timeField.setText(
                    String.format("%.4f ms", elapsedTime)
            );

            resultArea.setText(result.toString());

            messagesArea.setText(
                    methodName + " ejecutado correctamente."
            );

            procedureArea.appendText(
                    "\n====================================\n"
            );

            procedureArea.appendText(
                    "PROCESO FINALIZADO\n"
            );

            procedureArea.appendText(
                    "Resultado: " + result + "\n"
            );

        } catch (Exception e) {

            messagesArea.setText(
                    "Error al ejecutar: " + e.getMessage()
            );

            procedureArea.appendText(
                    "\nError: " + e.getMessage()
            );
        }
    }

    // METODO 01: BURBUJA
    @FXML
    private void handleBubbleSort() {
        executeSort(
                "BURBUJA",
                list -> BubbleSort.sort(list, this::writeLog)
        );
    }

    // METODO 02: QUICKSORT
    @FXML
    private void handleQuickSort() {
        executeSort(
                "QUICKSORT",
                list -> QuickSort.sort(list, this::writeLog)
        );
    }

    // METODO 03: RADIX SORT
    @FXML
    private void handleRadixSort() {
        executeSort(
                "RADIX SORT",
                list -> RadixSort.sort(list, this::writeLog)
        );
    }

    // METODO 04: SHELL SORT
    @FXML
    private void handleShellSort() {
        executeSort(
                "SHELL SORT",
                list -> ShellSort.sort(list, this::writeLog)
        );
    }

    // METODO 05: INTERCALACION
    @FXML
    private void handleIntercalationSort() {
        executeSort(
                "INTERCALACION",
                list -> IntercalationSort.sort(list, this::writeLog)
        );
    }

    // METODO 06: MEZCLA DIRECTA
    @FXML
    private void handleDirectMergeSort() {
        executeSort(
                "MEZCLA DIRECTA",
                list -> DirectMergeSort.sort(list, this::writeLog)
        );
    }

    // METODO 07: MEZCLA NATURAL
    @FXML
    private void handleNaturalMergeSort() {
        executeSort(
                "MEZCLA NATURAL",
                list -> NaturalMergeSort.sort(list, this::writeLog)
        );
    }

    // ESCRIBIR PROCEDIMIENTO
    private void writeLog(String message) {
        procedureArea.appendText(message + "\n");
    }

    // LIMPIAR TODO
    @FXML
    private void handleClearAll() {

        numbers.clear();

        numberField.clear();
        memoryArea.clear();
        procedureArea.clear();

        timeField.setText("0 ms");

        messagesArea.setText(
                "Todos los datos fueron eliminados."
        );

        countField.setText("0");
        resultArea.clear();

        quantityComboBox.setValue(10);
    }
}
