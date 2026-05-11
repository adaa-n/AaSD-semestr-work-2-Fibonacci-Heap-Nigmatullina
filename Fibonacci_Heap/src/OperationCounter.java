public class OperationCounter {
    private long count;

    // Увеличивает счетчик операций на 1
    public void increment() {
        count++;
    }

    // Увеличивает счетчик операций на заданное количество
    public void add(long value) {
        count += value;
    }

    // Возвращает текущее количество операций
    public long getCount() {
        return count;
    }

    // Сбрасывает счетчик в 0
    public void reset() {
        count = 0;
    }
}