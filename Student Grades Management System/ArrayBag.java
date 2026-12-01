package h_w_1;

public class ArrayBag<T> {

    private T[] bag;
    private int numberOfEntries;
    private static final int CAPACITY = 100;

    public ArrayBag() {
        bag = (T[]) new Object[CAPACITY];
        numberOfEntries = 0;
    }

    public boolean add(T item) {
    if (numberOfEntries == bag.length) {
        T[] largerBag = (T[]) new Object[bag.length * 2];

        for (int i = 0; i < numberOfEntries; i++) {
            largerBag[i] = bag[i];
        }

        bag = largerBag;
    }

    bag[numberOfEntries] = item;
    numberOfEntries++;

    return true;
}

    public boolean contains(T item) {
        for (int i = 0; i < numberOfEntries; i++) {
            if (item.equals(bag[i])) {
                return true;
            }
        }

        return false;
    }

    public int frequencyOf(T item) {// تعد كم مرة ظهر العنصر
        int frequency = 0;

        for (int i = 0; i < numberOfEntries; i++) {
            if (item.equals(bag[i])) {
                frequency++;
            }
        }

        return frequency;
    }

    public boolean remove(T item) {
        for (int i = 0; i < numberOfEntries; i++) {
            if (item.equals(bag[i])) {
                for (int j = i; j < numberOfEntries - 1; j++) {
                    bag[j] = bag[j + 1];//لمنع الفراغات تحريك لليسار
                }

                bag[numberOfEntries - 1] = null;
                numberOfEntries--;
                return true;
            }
        }

        return false;
    }

    public int size() {
        return numberOfEntries;
    }

    public boolean isEmpty() {
        return numberOfEntries == 0;
    }
}
