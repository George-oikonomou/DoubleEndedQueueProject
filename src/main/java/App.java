import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        DeQueue<Integer> myQueue = new DoubleEndedQueue<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            switch (choice = getUserChoice(scanner)) {
                case 1  -> pushToFront(myQueue, scanner);
                case 2  -> pushToRear(myQueue, scanner);
                case 3  -> popFromFront(myQueue);
                case 4  -> popFromRear(myQueue);
                case 5  -> displayFirstElement(myQueue);
                case 6  -> displayLastElement(myQueue);
                case 7  -> System.out.println("The queue is" + (myQueue.isEmpty() ? " " : " not ") + "empty");
                case 8  -> System.out.println("The size of the queue is: " + myQueue.size());
                case 9  -> {
                    myQueue.clear();
                    System.out.println("The queue has been cleared");
                }
                case 10 -> iterateQueue(myQueue);
                case 11 -> iterateDescendingQueue(myQueue);
                case 12 -> System.out.println("Exiting the program. Goodbye!");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 12);
    }

    private static void pushToFront(DeQueue<Integer> myQueue, Scanner scanner) {
        System.out.println("Enter the element you want to push at the front of the queue: ");
        myQueue.pushFirst(getUserChoice(scanner));
    }

    private static void pushToRear(DeQueue<Integer> myQueue, Scanner scanner) {
        System.out.println("Enter the element you want to push at the rear of the queue: ");
        myQueue.pushLast(getUserChoice(scanner));
    }

    private static void popFromFront(DeQueue<Integer> myQueue) {
        try {
            System.out.println("The element popped from the front of the queue is: " + myQueue.popFirst());
        } catch (NoSuchElementException e){
            System.out.println("The queue is empty");
        }
    }

    private static void popFromRear(DeQueue<Integer> myQueue) {
        try {
            System.out.println("The element popped from the rear of the queue is: " + myQueue.popLast());
        }catch (NoSuchElementException e){
            System.out.println("The queue is empty");
        }
    }

    private static void displayFirstElement(DeQueue<Integer> myQueue) {
        try {
             System.out.println("The first element of the queue is: " + myQueue.first());
        } catch (NoSuchElementException e){
            System.out.println("The queue is empty");
        }
    }

    private static void displayLastElement(DeQueue<Integer> myQueue) {
        try {
             System.out.println("The last element of the queue is: " + myQueue.last());
        } catch (NoSuchElementException e){
             System.out.println("The queue is empty");
        }
    }


    private static void iterateQueue(DeQueue<Integer> myQueue) {
        Iterator<Integer> iterator = myQueue.iterator();
        try {
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
        } catch (NoSuchElementException e){
            System.out.println("The queue is empty");
        } catch (ConcurrentModificationException e){
            System.out.println("The queue has been modified");
        }
    }

    private static void iterateDescendingQueue(DeQueue<Integer> myQueue) {
        Iterator<Integer> iterator = myQueue.descendingIterator();

        try {
            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
        } catch (NoSuchElementException e){
            System.out.println("The queue is empty");
        }
    }


    public static void showMenu() {
        System.out.println("""
          
             ________________________________________| MENU |________________________________________
            |                                                                                        |
            | 1. Push a new element at the front of the queue                                        |
            | 2. Push a new element at the rear of the queue                                         |
            | 3. Pop an element from the front of the queue                                          |
            | 4. Pop an element from the rear of the queue                                           |
            | 5. Return the first element of the queue                                               |
            | 6. Return the last element of the queue                                                |
            | 7. Check if the queue is empty                                                         |
            | 8. Get the size of the queue                                                           |
            | 9. Clear the queue                                                                     |
            | 10. Print the elements of the queue                                                    |
            | 11. Print the elements of the queue in reverse order.                                  |
            | 12. Exit                                                                               |
            |________________________________________________________________________________________|
            """);
    }
    private static int getUserChoice(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid integer.");
            scanner.next(); // Consume the invalid input
        }
        return scanner.nextInt();
    }
}