import java.util.NoSuchElementException;

public class DoubleEndedQueue<E> implements DeQueue<E> {

    private Object[] array;
    private int f;
    private int r;

    public DoubleEndedQueue () {
        this.array =  new Object[16];
        this.f = 0;
        this.r = 0;
    }

    @Override
    public void pushFirst(E elem) {
        if (f == r && array[f] != null) {
            throw new NoSuchElementException("Not enough space");
        } else {
            f = (f - 1 + array.length) % array.length;
            array[f] = elem;
        }
    }


    @Override
    public void pushLast(E elem) {
        if (f == r && array[f] != null)
            throw new NoSuchElementException("Not enough space");
        else
            array[r] = elem;
        r = (r + 1) % array.length;
    }

    @Override
    public E popFirst() {
        E elem;
        if (isEmpty()) {
            throw new NoSuchElementException("Empty queue");
        } else {
            elem = first();
            array[f] = null;
            f = (f + 1) % array.length;
        }
        return elem;
    }

    @Override
    public E popLast() {
        E elem;
        if (isEmpty()) {
            throw new NoSuchElementException("Empty queue");
        } else {
            elem = last();
            array[(r - 1 + array.length) % array.length] = null;
            r = (r - 1 + array.length) % array.length;
        }
        return elem;
    }


    @Override
    public E first() {
        if (isEmpty())
            throw new NoSuchElementException("Empty queue");
        else
            return (E) array[f];
    }

    @Override
    public E last() {
        if (isEmpty())
            throw new NoSuchElementException("Empty queue");
        else
            return (E) array[(r - 1 + array.length) % array.length];
    }


    @Override
    public boolean  isEmpty() {
        return (f == r);
    }

    @Override
    public int size() {
        if (r > f)
            return r - f;
        else if (r < f)
            return array.length - f + r;
        else
            return 0;
    }

    @Override
    public void clear() {
        this.array = null;
        this.f = 0;
        this.r = 0;
    }

//    @Override
//    public Iterator<E> iterator() {
//        return null;
//    }
//
//    @Override
//    public Iterator<E> descendingIterator() {
//        return null;
//    }

}
