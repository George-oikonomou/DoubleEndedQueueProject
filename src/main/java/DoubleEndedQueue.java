import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoubleEndedQueue<E> implements DeQueue<E> {

    private Object[] array;
    private int f;
    private int r;
    private volatile int modCount;

    public DoubleEndedQueue () {
        this.array =  new Object[4];
        this.f = 0;
        this.r = 0;
        this.modCount = 0;
    }

    public void setArray(Object[] array) {
        this.array = array;
    }

    @Override
    public void pushFirst(E elem) {
        f = (f - 1 + array.length) % array.length;
        array[f] = elem;
        incrementModCount();
        if (f == r)
            setDoubleCapacity();
    }

    private synchronized void incrementModCount() {
        modCount++;
    }


    @Override
    public void pushLast(E elem) {
        array[r] = elem;
        r = (r + 1) % array.length;
        incrementModCount();
        if (f == r)
            setDoubleCapacity();
    }

    @Override
    public E popFirst() {
        E elem = first();
        f = (f + 1) % array.length;
        incrementModCount();
        if (size()  <= array.length * 0.25 && array.length > 4)
            setHalfCapacity();
        return elem;
    }

    @Override
    public E popLast() {
        E elem = last();
        r = (r - 1 + array.length) % array.length;
        incrementModCount();
        if (size()  <= array.length * 0.25 && array.length > 4)
            setHalfCapacity();
        return elem;
    }


    @Override
    public E first() {
        if (isEmpty())
            throw new NoSuchElementException("Queue is empty");

        return (E) array[f];
    }

    @Override
    public E last() {
        if (isEmpty())
            throw new NoSuchElementException("Queue is empty");

        return (E) array[(r - 1 + array.length) % array.length];
    }


    @Override
    public boolean  isEmpty() { return f == r; }

    @Override
    public int size() {
        if (isEmpty())
            return 0;
        else if (r > f)
            return r - f;
        else
            return array.length - f + r;
    }

    @Override
    public void clear() {
        this.array = new Object[4];
        this.f = 0;
        this.r = 0;
        incrementModCount();
    }

    public void setDoubleCapacity () {
        Object[] newArray = new Object[array.length * 2];
        loop(newArray, array.length);
        setArray(newArray);
    }
    public void setHalfCapacity () {
        Object[] newArray = new Object[array.length / 2];
        loop(newArray, newArray.length/2);
        setArray(newArray);
    }

    public void loop(Object[] newArray, int length) {
        for (int i = 0; i < length; i++) {
            newArray[i] = array[f];
            f = (f + 1) % array.length;
        }
        f = 0;
        r = length;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private int currentIndex = f;
            private final int expectedModCount = modCount;

            @Override
            public boolean hasNext() {
                if (isEmpty())
                        throw new NoSuchElementException("Queue is empty");

                checkForConcurrentModification();
                return currentIndex != r;
            }

            @Override
            public E next() {
                if (isEmpty())
                    throw new NoSuchElementException("Queue is empty");
                 checkForConcurrentModification();

                 E element = (E) array[currentIndex];
                 currentIndex = (currentIndex + 1) % array.length;
                 return element;
            }

            private void checkForConcurrentModification() {
                if (expectedModCount != modCount)
                    throw new ConcurrentModificationException("Queue has been modified");
            }
        };
    }


        @Override
    public Iterator<E> descendingIterator() {
        return new Iterator<>() {
            private int currentIndex = (r - 1 + array.length) % array.length;
            private final int expectedModCount = modCount;

            @Override
            public boolean hasNext() {
                if (isEmpty())
                    throw new NoSuchElementException("Queue is empty");

                checkForConcurrentModification();
                return currentIndex != (f - 1 + array.length) % array.length;
            }

            @Override
            public E next() {
                if (isEmpty())
                    throw new NoSuchElementException("Queue is empty");
                checkForConcurrentModification();

                E element = (E) array[currentIndex];
                currentIndex = (currentIndex - 1 + array.length) % array.length;
                return element;
            }

            private void checkForConcurrentModification() {
                if (expectedModCount != modCount)
                    throw new ConcurrentModificationException("Queue has been modified");
            }
        };
    }
}