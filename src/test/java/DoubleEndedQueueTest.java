import org.junit.Test;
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
}
