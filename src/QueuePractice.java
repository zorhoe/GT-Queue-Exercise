import java.util.Queue;
import java.util.LinkedList;
import java.util.Arrays;

public class QueuePractice {

    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.addAll(Arrays.asList("Alice", "Bob", "Charlie", "David"));

        System.out.println("The queue is: " + queue);

        String frontPerson = queue.peek();
        System.out.println("The person at the front is: " + frontPerson);

        String removedPerson = queue.remove();

        System.out.println("After removing one person, the queue is: " + queue);

        queue.remove();
        System.out.println("After removing another person, the queue is: " + queue);

        int currentSize = queue.size();
        System.out.println("The current size of the queue is: " + currentSize);

        boolean isEmpty = queue.isEmpty();
        System.out.println("Is the queue empty? " + isEmpty);
    }
}