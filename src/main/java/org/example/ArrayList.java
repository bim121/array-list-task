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
        return (size == capacity);
    }

    private void indexIsCorrectForAdd(int index) {
        if (size < index || index < 0) {
            throw new ArrayListIndexOutOfBoundsException("Индекс не существует");
        }
    }

    private void indexIsCorrectForExistingElement(int index) {
        if (size <= index || index < 0) {
            throw new ArrayListIndexOutOfBoundsException("Индекс не существует");
        }
    }

    private void extendArray() {
        capacity *=  MULTIPLE_SIZE;
        array = Arrays.copyOf(array, (int) capacity);
    }

    private void shiftLeft(int index) {

        for (int i = index; i <  size - 1; i++) {
            array[i] = array[i + 1];
        }

        array[size - 1] = null;
        size--;
    }

    private void shiftRight(int index) {
        size++;

        for (int i = size - 1; i > index; i--) {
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
        indexIsCorrectForAdd(index);

        if (isFilled()) {
            extendArray();
        }

        shiftRight(index);

        array[index] = value;
    }

    @Override
    public void addAll(List<T> list) {

         while (size + list.size() > capacity) {
             extendArray();
         }

        for (int i = 0; i < list.size(); i++) {
            array[size++] = list.get(i);
        }
    }

    @Override
    public T get(int index) {
        indexIsCorrectForExistingElement(index);
        return array[index];
    }

    @Override
    public void set(T value, int index) {
        indexIsCorrectForExistingElement(index);

        array[index] = value;
    }

    @Override
    public T remove(int index) {
        indexIsCorrectForExistingElement(index);
        T removedObject = get(index);

        if (Objects.equals(removedObject, null)) {
            return null;
        }

        shiftLeft(index);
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