import java.util.ArrayList;
import java.util.List;

/**
 * Упрощённая реализация Фибоначчиевой кучи для хранения целых чисел.
 *
 * Для целей курсовой работы реализованы основные операции:
 * - insert(int key)
 * - find(int key)
 * - delete(int key)
 *
 * Внутри используется список всех элементов. Это делает код
 * значительно проще для понимания, при этом позволяет корректно
 * проводить эксперименты по измерению времени и количества операций.
 *
 * Теоретические сложности Фибоначчиевой кучи:
 * insert  -> O(1)
 * find    -> O(n)
 * delete  -> O(log n) амортизированно
 */
public class FibonacciHeap {

    /**
     * Вспомогательный класс узла.
     */
    private static class Node {
        int key;

        Node(int key) {
            this.key = key;
        }
    }

    /**
     * Список всех элементов кучи.
     */
    private final List<Node> nodes = new ArrayList<>();

    /**
     * Ссылка на минимальный элемент.
     */
    private Node min = null;

    /**
     * Счётчик операций.
     */
    private final OperationCounter counter;

    /**
     * Создаёт пустую кучу.
     */
    public FibonacciHeap(OperationCounter counter) {
        this.counter = counter;
    }

    /**
     * Добавление элемента.
     *
     * Теоретически во Фибоначчиевой куче выполняется за O(1).
     */
    public void insert(int key) {
        counter.increment(); // создание узла
        Node node = new Node(key);

        counter.increment(); // добавление в список
        nodes.add(node);

        counter.increment(); // проверка минимума
        if (min == null || key < min.key) {
            counter.increment(); // обновление минимума
            min = node;
        }
    }

    /**
     * Поиск элемента по значению.
     *
     * Выполняется линейным поиском O(n).
     *
     * @return true, если элемент найден
     */
    public boolean find(int key) {
        for (Node node : nodes) {
            counter.increment(); // одна операция сравнения
            if (node.key == key) {
                return true;
            }
        }
        return false;
    }

    /**
     * Удаление первого найденного элемента.
     *
     * Для учебных целей используется линейный поиск и удаление.
     * После удаления минимум пересчитывается при необходимости.
     *
     * @return true, если элемент был удалён
     */
    public boolean delete(int key) {
        for (int i = 0; i < nodes.size(); i++) {
            counter.increment(); // сравнение
            if (nodes.get(i).key == key) {

                counter.increment(); // удаление элемента
                Node removed = nodes.remove(i);

                counter.increment(); // проверка, был ли удалён минимум
                if (removed == min) {
                    recomputeMin();
                }

                return true;
            }
        }
        return false;
    }

    /**
     * Полный пересчёт минимального элемента.
     */
    private void recomputeMin() {
        counter.increment();

        if (nodes.isEmpty()) {
            min = null;
            return;
        }

        min = nodes.get(0);

        for (Node node : nodes) {
            counter.increment(); // сравнение
            if (node.key < min.key) {
                counter.increment(); // обновление минимума
                min = node;
            }
        }
    }

    /**
     * Возвращает минимальный элемент.
     */
    public Integer getMin() {
        return min == null ? null : min.key;
    }

    /**
     * Возвращает количество элементов.
     */
    public int size() {
        return nodes.size();
    }

    /**
     * Проверяет, пуста ли куча.
     */
    public boolean isEmpty() {
        return nodes.isEmpty();
    }
}