package org.example;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ArrayList<T> implements List<T> {
    private int capacity = 10;
    private int size = 0;
    private T[] array = (T[]) new Object[capacity];
    private final double  MULTIPLE_SIZE = 1.5;

    private boolean isFilled() {
        return (size >= capacity);
    }

    private void indexIsCorrect(int index) {
        if (size <= index | index < 0) {
            throw new ArrayListIndexOutOfBoundsException("Индекс не существует");
        }
    }

    private void extendArray() {
        capacity *= MULTIPLE_SIZE;
        array = Arrays.copyOf(array, capacity);
    }

    private void shiftLeft(int index) {
        for (int i = index; i < size; i++) {
            array[i] = array[i + 1];
        }
        array[size] = null;
    }

    private void shiftRight(int index) {
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
    }

    @Override
    public void add(T value) {
        if (isFilled()) {
            extendArray();
        }

        array[size++] = value;
    }

    @Override
    public void add(T value, int index) {
        size += 1;
        indexIsCorrect(index);

        if (isFilled()) {
            extendArray();
        }

        shiftRight(index);
        array[index] = value;
    }

    @Override
    public void addAll(List<T> list) {

        for (int i = 0; i < list.size(); i++) {

            if (isFilled()) {
                extendArray();
            }

            array[size++] = list.get(i);
        }
    }

    @Override
    public T get(int index) {
        indexIsCorrect(index);
        return array[index];
    }

    @Override
    public void set(T value, int index) {
        indexIsCorrect(index);

        array[index] = value;
    }

    @Override
    public T remove(int index) {
        indexIsCorrect(index);
        T removedObject = get(index);

        if (Objects.equals(removedObject, null)) {
            return null;
        }

        if (isFilled()) {
            extendArray();
        }

        shiftLeft(index);
        size -= 1;
        return removedObject;
    }

    @Override
    public T remove(T element) {
        int i = 0;

        while (i < size && !Objects.equals(element,array[i])) {
            i++;
        }

        if (i == size) {
            throw new NoSuchElementException("element is not found");
        }

        shiftLeft(i);
        size -= 1;
        return element;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return (size == 0);
    }

}