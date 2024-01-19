import org.junit.Test;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.Assert.*;
public class DoubleEndedQueueTest {

    public DoubleEndedQueueTest() {
    }

    @Test
    public void testArrayQueue() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 8;

        for (int i = 0; i < count; i++) {
            q.pushFirst(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.first(), (Integer) i);
        }

        int current = q.size();
        while (!q.isEmpty()) {
            assertEquals(q.size(), current);
            q.popFirst();
            current--;
        }
        assertTrue(q.isEmpty());

        q.clear();

        for (int i = 0; i < count; i++) {
            q.pushLast(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.last(), (Integer) i);
        }

        current = count ;

        while (!q.isEmpty()) {
            assertEquals(q.size(), current);
            q.popLast();
            current--;
        }
        assertTrue(q.isEmpty());

    }

    @Test
    public void testPushFirst() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 8;

        for (int i = 0; i < count; i++) {
            q.pushFirst(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.first(), (Integer) i);
        }
        //7 6 5 4 3 2 1 0 (8)
        for (int i = count - 1; i > 0; i--) {
            assertEquals(q.popFirst(), Integer.valueOf(i));
        }
    }
    @Test
    public void testPushLast() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 8;

        for (int i = 0; i < count; i++) {
            q.pushLast(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.last(), (Integer) i);
        }
        //0 1 2 3 4 5 6 7 (8)
        for (int i = count - 1/*7*/; i > 0; i--) {
            assertEquals(q.popLast(), Integer.valueOf(i));
        }
    }
    @Test
    public void testPopFirst() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 8;

        for (int i = 0; i < count; i++) {
            q.pushFirst(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.first(), (Integer) i);
        }

        int current = q.size();
        while (!q.isEmpty()) {
            assertEquals(q.size(), current);
            q.popFirst();
            current--;
        }
        assertTrue(q.isEmpty());
    }

    @Test
    public void testPopLast() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 8;

        for (int i = 0; i < count; i++) {
            q.pushLast(i);
            assertEquals(q.last(), Integer.valueOf(i));
            assertEquals(q.size(), i + 1);
            assertEquals(q.last(), (Integer) i);
        }

        int current = count ;

        while (!q.isEmpty()) {
            assertEquals(q.size(), current);
            Integer poppedElement = q.popLast();
            assertEquals(current - 1, poppedElement.intValue());
            current--;
        }
        assertTrue(q.isEmpty());
    }
    @Test
    public void testFirst() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 10000;

        for (int i = 0; i < count; i++) {
            q.pushFirst(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.first(), (Integer) i);
        }
        assertEquals(q.first(), Integer.valueOf(count - 1));
    }
    @Test
    public void testLast() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 100000;

        for (int i = 0; i < count; i++) {
            q.pushLast(i);
            assertEquals(q.size(), i + 1);
            assertEquals(q.last(), (Integer) i);
        }
        assertEquals(q.last(), Integer.valueOf(count - 1));
    }
    @Test
    public void testIsEmpty() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 100000;

        for (int i = 0; i < count; i++) {
            q.pushFirst(i);
            assertFalse(q.isEmpty());
            assertEquals(q.size(), i + 1);
            assertEquals(q.first(), (Integer) i);
        }

        int current = q.size();

        assertFalse(q.isEmpty());

        while (!q.isEmpty()) {
            assertEquals(q.size(), current);
            q.popFirst();
            current--;
        }

        assertTrue(q.isEmpty());
    }
    @Test
    public void testSize() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 1000000;

        for (int i = 0; i < count; i++) {
            assertEquals(q.size(), i );
            q.pushLast(i);
            assertEquals(q.last(), (Integer) i);
        }

        int current = count ;

        while (!q.isEmpty()) {
            assertEquals(q.size(), current);
            q.popLast();
            current--;
        }
        assertTrue(q.isEmpty());
    }
    @Test
    public void testClear() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 6969;

        for (int i = 0; i < count; i++)
            q.pushFirst(i);

        assertFalse(q.isEmpty());
        assertEquals(q.size(), count);
        q.clear();
        assertTrue(q.isEmpty());
        assertEquals(q.size(), 0);
    }

    @Test
    public void testSetArray() {
        DoubleEndedQueue<Integer> q = new DoubleEndedQueue<>();
        assertTrue(q.isEmpty());

        int count = 8;

        Object[] array = new Object[count];

        for (int i = 0; i < count; i++) {
            array[i] = i;
        }

        q.setArray(array);

        for (int i = 0; i < count; i++) {
            assertEquals(q.first(), Integer.valueOf(i));
            q.popFirst();
        }
    }


    @Test
    public void descendingIteratorHasNextReturnsFalseWhenQueueIsEmpty() {
            DeQueue<Integer> q = new DoubleEndedQueue<>();
            Iterator<Integer> iterator = q.descendingIterator();
            assertFalse(iterator.hasNext());
    }

    @Test
    public void descendingIteratorHasNextReturnsTrueWhenQueueIsNotEmpty() {
            DeQueue<Integer> q = new DoubleEndedQueue<>();
            q.pushLast(1);
            Iterator<Integer> iterator = q.descendingIterator();
            assertTrue(iterator.hasNext());
    }

    @Test(expected = NoSuchElementException.class)
    public void descendingIteratorNextThrowsExceptionWhenNoElements() {
            DeQueue<Integer> q = new DoubleEndedQueue<>();
            Iterator<Integer> iterator = q.descendingIterator();
            iterator.next();
    }

    @Test
    public void descendingIteratorNextReturnsLastElementFirst() {
            DeQueue<Integer> q = new DoubleEndedQueue<>();
            q.pushLast(1);
            q.pushLast(2);
            Iterator<Integer> iterator = q.descendingIterator();
            assertEquals(Integer.valueOf(2), iterator.next());
    }

    @Test(expected = ConcurrentModificationException.class)
    public void descendingIteratorNextThrowsExceptionWhenQueueModifiedDuringIteration() {
            DeQueue<Integer> q = new DoubleEndedQueue<>();
            q.pushLast(1);
            q.pushLast(2);
            Iterator<Integer> iterator = q.descendingIterator();
            q.pushLast(3);
            iterator.next();
    }

    @Test
    public void testMixedOperations() {
        DeQueue<Integer> q = new DoubleEndedQueue<>();

        assertTrue(q.isEmpty());
        for (int i = 1; i < 160; i += 2) {
            q.pushFirst(i);
            q.pushLast(i+1);
        }

        for (int i = 160; i > 80; i -= 2) {
            assertEquals(Integer.valueOf(i-1), q.popFirst());
            assertEquals(Integer.valueOf(i), q.popLast());
        }

        for (int i = 80; i > 0; i -= 2) {
            assertEquals(Integer.valueOf(i-1), q.first());
            assertEquals(Integer.valueOf(i), q.last());
            q.popFirst();
            q.popLast();
            if (i > 2) {
                assertEquals(Integer.valueOf(i-3), q.first());
                assertEquals(Integer.valueOf(i-2), q.last());
            }
        }

        assertTrue(q.isEmpty());


        for (int i = 0; i < 250; i += 4) {
            q.pushLast(i);
            q.pushFirst(i+4);

        }
        int half = q.first()/2;
        for (int i = q.first(); i >= half; i -= 4) {
            assertEquals(Integer.valueOf(i), q.popFirst());
            assertEquals(Integer.valueOf(i-4), q.popLast());
        }
        half = q.first();
        for (int i = half; i >0; i -= 4) {
            assertEquals(Integer.valueOf(i), q.first());
            assertEquals(Integer.valueOf(i-4), q.last());
            q.popLast();
            q.popFirst();
            if (i > 4) {
                assertEquals(Integer.valueOf(i-4), q.first());
                assertEquals(Integer.valueOf(i-8), q.last());
            }
        }

        assertTrue(q.isEmpty());
    }
}