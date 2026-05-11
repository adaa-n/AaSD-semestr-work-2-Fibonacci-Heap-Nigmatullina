public class BenchmarkResult {
    private final long timeNano;
    private final long operations;


    public BenchmarkResult(long timeNano, long operations) {
        this.timeNano = timeNano;
        this.operations = operations;
    }


    public long getTimeNano() {
        return timeNano;
    }

    // Возвращает количество операций
    public long getOperations() {
        return operations;
    }

    // Возвращает строку для сохранения в CSV-файл
    public String toCsv() {
        return timeNano + ";" + operations;
    }

    @Override
    public String toString() {
        return "BenchmarkResult { " +
                "timeNano = " + timeNano +
                ", operations = " + operations +
                " }";
    }
}