import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoubleEndedQueue<E> implements DeQueue<E> {

    private Object[] array;
    private int f;
    private int r;
    private int modCount;

    public DoubleEndedQueue () {
        this.array =  new Object[16];
        this.f = 0;
        this.r = 0;
        this.modCount = 0;
    }

    @Override
    public void pushFirst(E elem) {
        if (f == r && array[f] != null)
            throw new NoSuchElementException("Not enough space");

        f = (f - 1 + array.length) % array.length;
        array[f] = elem;
        modCount++;
    }


    @Override
    public void pushLast(E elem) {
        if (f == r && array[f] != null)
            throw new NoSuchElementException("Not enough space");

        array[r] = elem;
        r = (r + 1) % array.length;
        modCount++;
    }

    @Override
    public E popFirst() {
        E elem;
        if (isEmpty())
            throw new NoSuchElementException("Empty queue");

        elem = first();
        array[f] = null;
        f = (f + 1) % array.length;
        modCount++;
        return elem;
    }

    @Override
    public E popLast() {
        E elem;
        if (isEmpty())
            throw new NoSuchElementException("Empty queue");

        elem = last();
        array[(r - 1 + array.length) % array.length] = null;
        r = (r - 1 + array.length) % array.length;
        modCount++;
        return elem;
    }


    @Override
    public E first() {
        if (isEmpty())
            throw new NoSuchElementException("Empty queue");

        return (E) array[f];
    }

    @Override
    public E last() {
        if (isEmpty())
            throw new NoSuchElementException("Empty queue");

        return (E) array[(r - 1 + array.length) % array.length];
    }


    @Override
    public boolean  isEmpty() { return f == r; }

    @Override
    public int size() {
        return isEmpty() ? 0
                         : (r > f)
                            ? r - f
                            : array.length - f + r;
    }

    @Override
    public void clear() {
        this.array = new Object[16];
        this.f = 0;
        this.r = 0;
        modCount++;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
             private int currentIndex = f;
             private final int expectedModCount = modCount;

             @Override
             public boolean hasNext() {
                    checkForConcurrentModification();
                    return currentIndex != r;
             }

             @Override
             public E next() {
                 checkForConcurrentModification();
                 if (!hasNext())
                     throw new NoSuchElementException();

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
        return new Iterator<E>() {
            private int currentIndex = (r - 1 + array.length) % array.length;
            private final int expectedModCount = modCount;

            @Override
            public boolean hasNext() {
                checkForConcurrentModification();
                return currentIndex != (f - 1 + array.length) % array.length;
            }

            @Override
            public E next() {
                checkForConcurrentModification();
                if (!hasNext())
                    throw new NoSuchElementException();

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