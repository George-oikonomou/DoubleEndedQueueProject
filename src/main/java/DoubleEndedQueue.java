import javax.lang.model.element.Element;
import java.util.NoSuchElementException;

public class DoubleEndedQueue implements DeQueue {

    private int size;
    private int fullSize;
    private Element[] array;
    private int f;
    private int r;

    public DoubleEndedQueue () {
        this.size = 0;
        this.fullSize = 10;
        this.array = new Element[fullSize];
        this.f = fullSize/2;
        this.r = fullSize/2;
    }

    @Override
    public void pushFirst(Object elem) {
        if (isEmpty()) {
            array[f] = (Element) elem;
        } else if (f == 0) {
            throw new NoSuchElementException("Not enough space");
        } else {
            array[f-1] = (Element) elem;
            f--;
        }
        size ++;
    }

    @Override
    public void pushLast(Object elem) {
        if (isEmpty()) {
            array[f] = (Element) elem;
        } else if (r == fullSize) {
            throw new NoSuchElementException("Not enough space");
        } else {
            array[r+1] = (Element) elem;
            r++;
        }
        size ++;
    }

    @Override
    public Object popFirst() {
        Element elem;
        if (isEmpty()) {
            throw new NoSuchElementException("Empty queue");
        } else {
            elem = array[f];
            array[f] = null;
            if (f != r)
                f++;
        }
        size--;
        return elem;
    }

    @Override
    public Object popLast() {
        Element elem;
        if (isEmpty()) {
            throw new NoSuchElementException("Empty queue");
        } else {
            elem = array[r];
            array[r] = null;
            if (f != r)
                r--;
        }
        size--;
        return elem;
    }

    @Override
    public Object first() {
        return f;
    }

    @Override
    public Object last() {
        return r;
    }

    @Override
    public boolean isEmpty() {
        return (size == 0);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        this.size = 0;
        this.fullSize = 0;
        this.array = new Element[fullSize];
        this.f = fullSize;
        this.r = fullSize;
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
