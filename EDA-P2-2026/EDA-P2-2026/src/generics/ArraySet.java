package generics;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArraySet<T> implements Iterable<T> {

    private final T[] array;
    private int firstEmptyPos;

    public ArraySet(Class<T> c, int size) {
        firstEmptyPos = 0;
        array = (T[]) Array.newInstance(c, size);
    }

    public boolean add(T element) {
        if (element == null) {
            return false;
        }

        if (firstEmptyPos == array.length) {
            return false;
        }

        if (contains(element)) {
            return false;
        }

        array[firstEmptyPos] = element;
        firstEmptyPos++;

        return true;
    }

    public T get(int position) {
        if (position < 0 || position >= firstEmptyPos) {
            throw new IndexOutOfBoundsException("Invalid position: " + position);
        }

        return array[position];
    }

    public boolean isEmpty() {
        return firstEmptyPos == 0;
    }

    public boolean contains(T element) {
        boolean found = false;
        int position = 0;

        while (position < firstEmptyPos && !found) {
            if (array[position].equals(element)) {
                found = true;
            }

            position++;
        }

        return found;
    }

    public boolean remove(T element) {
        int position = 0;
        int foundPosition = -1;

        while (position < firstEmptyPos && foundPosition == -1) {
            if (array[position].equals(element)) {
                foundPosition = position;
            }

            position++;
        }

        if (foundPosition == -1) {
            return false;
        }

        for (int i = foundPosition; i < firstEmptyPos - 1; i++) {
            array[i] = array[i + 1];
        }

        firstEmptyPos--;
        array[firstEmptyPos] = null;

        return true;
    }

    public int size() {
        return firstEmptyPos;
    }

    public int maxSize() {
        return array.length;
    }

    @Override
    public Iterator<T> iterator() {
        return new ArraySetIterator();
    }

    private class ArraySetIterator implements Iterator<T> {

        private int currentPos;

        public ArraySetIterator() {
            currentPos = 0;
        }

        @Override
        public boolean hasNext() {
            return currentPos < firstEmptyPos;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in ArraySet");
            }

            T element = array[currentPos];
            currentPos++;

            return element;
        }

    }

}
