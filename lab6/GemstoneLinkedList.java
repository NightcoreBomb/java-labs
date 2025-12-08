package lab6;

import lab5.Gemstone;
import java.util.*;

/**
 * Власна реалізація колекції для збереження об'єктів типу Gemstone.
 * Реалізує інтерфейс List та використовує однозв'язний список як внутрішню структуру.
 *
 * Варіант: C₂ = 0 (List), C₃ = 1 (однозв'язний список)
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class GemstoneLinkedList implements List<Gemstone> {

    /**
     * Внутрішній клас, що представляє вузол однозв'язного списку.
     */
    private static class Node {
        Gemstone data;
        Node next;

        Node(Gemstone data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;
    private int modCount;

    /**
     * Порожній конструктор.
     * Створює порожню колекцію.
     */
    public GemstoneLinkedList() {
        this.head = null;
        this.size = 0;
        this.modCount = 0;
    }

    /**
     * Конструктор, що приймає один об'єкт Gemstone.
     *
     * @param gemstone об'єкт для додавання в колекцію
     */
    public GemstoneLinkedList(Gemstone gemstone) {
        this();
        if (gemstone != null) {
            add(gemstone);
        }
    }

    /**
     * Конструктор, що приймає стандартну колекцію об'єктів Gemstone.
     *
     * @param collection колекція об'єктів для додавання
     */
    public GemstoneLinkedList(Collection<? extends Gemstone> collection) {
        this();
        if (collection != null) {
            addAll(collection);
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override
    public Iterator<Gemstone> iterator() {
        return new GemstoneIterator();
    }

    /**
     * Внутрішній клас ітератора для обходу колекції.
     */
    private class GemstoneIterator implements Iterator<Gemstone> {
        private Node current = head;
        private Node previous = null;
        private Node beforePrevious = null;
        private int expectedModCount = modCount;
        private boolean canRemove = false;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Gemstone next() {
            checkForComodification();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            beforePrevious = previous;
            previous = current;
            current = current.next;
            canRemove = true;
            return previous.data;
        }

        @Override
        public void remove() {
            checkForComodification();
            if (!canRemove) {
                throw new IllegalStateException();
            }

            if (beforePrevious == null) {
                head = current;
            } else {
                beforePrevious.next = current;
            }

            size--;
            modCount++;
            expectedModCount = modCount;
            canRemove = false;
            previous = beforePrevious;
        }

        private void checkForComodification() {
            if (modCount != expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override
    public Object[] toArray() {
        Object[] result = new Object[size];
        int i = 0;
        for (Node current = head; current != null; current = current.next) {
            result[i++] = current.data;
        }
        return result;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        if (a.length < size) {
            a = (T[]) java.lang.reflect.Array.newInstance(
                    a.getClass().getComponentType(), size);
        }

        int i = 0;
        Object[] result = a;
        for (Node current = head; current != null; current = current.next) {
            result[i++] = current.data;
        }

        if (a.length > size) {
            a[size] = null;
        }

        return a;
    }

    @Override
    public boolean add(Gemstone gemstone) {
        if (head == null) {
            head = new Node(gemstone);
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(gemstone);
        }
        size++;
        modCount++;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        if (head == null) {
            return false;
        }

        if (Objects.equals(head.data, o)) {
            head = head.next;
            size--;
            modCount++;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (Objects.equals(current.next.data, o)) {
                current.next = current.next.next;
                size--;
                modCount++;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object e : c) {
            if (!contains(e)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends Gemstone> c) {
        boolean modified = false;
        for (Gemstone e : c) {
            if (add(e)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean addAll(int index, Collection<? extends Gemstone> c) {
        checkPositionIndex(index);

        if (c.isEmpty()) {
            return false;
        }

        if (index == 0) {
            Node oldHead = head;
            Node newHead = null;
            Node tail = null;

            for (Gemstone e : c) {
                Node newNode = new Node(e);
                if (newHead == null) {
                    newHead = newNode;
                    tail = newNode;
                } else {
                    tail.next = newNode;
                    tail = newNode;
                }
            }

            if (tail != null) {
                tail.next = oldHead;
            }
            head = newHead;
        } else {
            Node prev = getNodeAt(index - 1);
            Node oldNext = prev.next;

            for (Gemstone e : c) {
                Node newNode = new Node(e);
                prev.next = newNode;
                prev = newNode;
            }

            prev.next = oldNext;
        }

        size += c.size();
        modCount++;
        return true;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        Iterator<Gemstone> it = iterator();
        while (it.hasNext()) {
            if (c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Iterator<Gemstone> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        head = null;
        size = 0;
        modCount++;
    }

    @Override
    public Gemstone get(int index) {
        checkElementIndex(index);
        return getNodeAt(index).data;
    }

    /**
     * Допоміжний метод для отримання вузла за індексом.
     *
     * @param index індекс вузла
     * @return вузол за вказаним індексом
     */
    private Node getNodeAt(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    @Override
    public Gemstone set(int index, Gemstone element) {
        checkElementIndex(index);
        Node node = getNodeAt(index);
        Gemstone oldValue = node.data;
        node.data = element;
        return oldValue;
    }

    @Override
    public void add(int index, Gemstone element) {
        checkPositionIndex(index);

        if (index == 0) {
            Node newNode = new Node(element);
            newNode.next = head;
            head = newNode;
        } else {
            Node prev = getNodeAt(index - 1);
            Node newNode = new Node(element);
            newNode.next = prev.next;
            prev.next = newNode;
        }

        size++;
        modCount++;
    }

    @Override
    public Gemstone remove(int index) {
        checkElementIndex(index);

        Gemstone removedData;

        if (index == 0) {
            removedData = head.data;
            head = head.next;
        } else {
            Node prev = getNodeAt(index - 1);
            removedData = prev.next.data;
            prev.next = prev.next.next;
        }

        size--;
        modCount++;
        return removedData;
    }

    @Override
    public int indexOf(Object o) {
        int index = 0;
        for (Node current = head; current != null; current = current.next) {
            if (Objects.equals(current.data, o)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        int index = 0;
        int lastIndex = -1;
        for (Node current = head; current != null; current = current.next) {
            if (Objects.equals(current.data, o)) {
                lastIndex = index;
            }
            index++;
        }
        return lastIndex;
    }

    @Override
    public ListIterator<Gemstone> listIterator() {
        return new GemstoneListIterator(0);
    }

    @Override
    public ListIterator<Gemstone> listIterator(int index) {
        checkPositionIndex(index);
        return new GemstoneListIterator(index);
    }

    /**
     * Внутрішній клас ListIterator для двостороннього обходу.
     */
    private class GemstoneListIterator implements ListIterator<Gemstone> {
        private Node current;
        private Node lastReturned = null;
        private int nextIndex;
        private int expectedModCount = modCount;

        GemstoneListIterator(int index) {
            current = (index == size) ? null : getNodeAt(index);
            nextIndex = index;
        }

        @Override
        public boolean hasNext() {
            return nextIndex < size;
        }

        @Override
        public Gemstone next() {
            checkForComodification();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = current;
            current = current.next;
            nextIndex++;
            return lastReturned.data;
        }

        @Override
        public boolean hasPrevious() {
            return nextIndex > 0;
        }

        @Override
        public Gemstone previous() {
            checkForComodification();
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            current = (current == null) ? getNodeAt(size - 1) : getNodeAt(nextIndex - 1);
            lastReturned = current;
            nextIndex--;
            return lastReturned.data;
        }

        @Override
        public int nextIndex() {
            return nextIndex;
        }

        @Override
        public int previousIndex() {
            return nextIndex - 1;
        }

        @Override
        public void remove() {
            checkForComodification();
            if (lastReturned == null) {
                throw new IllegalStateException();
            }

            GemstoneLinkedList.this.remove(nextIndex - 1);
            nextIndex--;
            lastReturned = null;
            expectedModCount = modCount;
        }

        @Override
        public void set(Gemstone gemstone) {
            checkForComodification();
            if (lastReturned == null) {
                throw new IllegalStateException();
            }
            lastReturned.data = gemstone;
        }

        @Override
        public void add(Gemstone gemstone) {
            checkForComodification();
            GemstoneLinkedList.this.add(nextIndex, gemstone);
            nextIndex++;
            lastReturned = null;
            expectedModCount = modCount;
        }

        private void checkForComodification() {
            if (modCount != expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override
    public List<Gemstone> subList(int fromIndex, int toIndex) {
        checkPositionIndex(fromIndex);
        checkPositionIndex(toIndex);
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex > toIndex");
        }

        GemstoneLinkedList sublist = new GemstoneLinkedList();
        Node current = getNodeAt(fromIndex);
        for (int i = fromIndex; i < toIndex; i++) {
            sublist.add(current.data);
            current = current.next;
        }
        return sublist;
    }

    /**
     * Перевіряє, чи є індекс валідним для операцій доступу до елементів.
     *
     * @param index індекс для перевірки
     * @throws IndexOutOfBoundsException якщо індекс невалідний
     */
    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Index: " + index + ", Size: " + size);
        }
    }

    /**
     * Перевіряє, чи є індекс валідним для операцій вставки.
     *
     * @param index індекс для перевірки
     * @throws IndexOutOfBoundsException якщо індекс невалідний
     */
    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    "Index: " + index + ", Size: " + size);
        }
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        for (Node current = head; current != null; current = current.next) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}