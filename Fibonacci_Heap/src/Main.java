import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Главный класс программы, который
// генерирует 1000 случ чисел, выполняет вставку, 100 поисков, 1000 удалений, замер времени и кол-ва итераций, сохранение результатов

public class Main {

    private static final int DATA_SIZE = 10000;
    private static final int FIND_COUNT = 100;
    private static final int DELETE_COUNT = 1000;

    public static void main(String[] args) {

        Random random = new Random();

        // Генерация массива случайных чисел
        int[] data = new int[DATA_SIZE];

        for (int i = 0; i < DATA_SIZE; i++) {
            data[i] = random.nextInt(100000);
        }

        // Создание кучи и счётчика операций
        OperationCounter counter = new OperationCounter();
        FibonacciHeap heap = new FibonacciHeap(counter);

        // Списки результатов
        List<BenchmarkResult> insertResults = new ArrayList<>();
        List<BenchmarkResult> findResults = new ArrayList<>();
        List<BenchmarkResult> deleteResults = new ArrayList<>();

        // INSERT
        System.out.println("\n=== INSERT TEST ===");

        for (int value : data) {

            counter.reset();

            long start = System.nanoTime();

            heap.insert(value);

            long end = System.nanoTime();

            BenchmarkResult result = new BenchmarkResult(end - start, counter.getCount());

            insertResults.add(result);
        }
        // Сохранение CSV
        saveResults("insert_results.csv", insertResults);
        // Вывод средней статистики
        printAverage("INSERT", insertResults);

        // FIND
        System.out.println("\n=== FIND TEST ===");

        for (int i = 0; i < FIND_COUNT; i++) {

            int value = data[random.nextInt(DATA_SIZE)];

            counter.reset();

            long start = System.nanoTime();

            heap.find(value);

            long end = System.nanoTime();

            BenchmarkResult result = new BenchmarkResult(end - start, counter.getCount());

            findResults.add(result);
        }
        // Сохранение CSV
        saveResults("find_results.csv", insertResults);
        // Вывод средней статистики
        printAverage("FIND", insertResults);




        // DELETE
        System.out.println("\n=== DELETE TEST ===");

        for (int i = 0; i < DELETE_COUNT; i++) {

            int value = data[random.nextInt(DATA_SIZE)];

            counter.reset();

            long start = System.nanoTime();

            heap.delete(value);

            long end = System.nanoTime();

            BenchmarkResult result = new BenchmarkResult(end - start, counter.getCount());

            deleteResults.add(result);
        }

        // Сохранение CSV
        saveResults("delete_results.csv", deleteResults);
        // Вывод средней статистики
        printAverage("DELETE", deleteResults);

        System.out.println("\nГотово!");
    }

    // Сохранение результатов в CSV файл
    private static void saveResults( String fileName, List<BenchmarkResult> results) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            writer.println("timeNano; operations");

            for (BenchmarkResult result : results) {
                writer.println(result.toCsv());
            }

            System.out.println("Файл сохранён: " + fileName);

        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + fileName);
            e.printStackTrace();
        }
    }

    // Вывод средней статистики
    private static void printAverage( String operationName, List<BenchmarkResult> results) {

        long totalTime = 0;
        long totalOperations = 0;

        for (BenchmarkResult result : results) {
            totalTime += result.getTimeNano();
            totalOperations += result.getOperations();
        }

        double avgTime = (double) totalTime / results.size();

        double avgOperations = (double) totalOperations / results.size();

        System.out.println("\n=== " + operationName + " AVERAGE ===");

        System.out.println("Среднее время (ns): " + avgTime);

        System.out.println("Среднее количество операций: " + avgOperations);
    }
}