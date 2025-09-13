import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class QueuePractice {
    public static void main(String[] args){
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        queue.add(3);
        queue.addAll(Arrays.asList(3,4,5,4,2,2));

        // System.out.println(queue);

        // System.out.println(queue.peek());
        // System.out.println(queue.poll());
        // System.out.println(queue.peek());
        

        // Queue linkedQueue = new LinkedList<>();
        // linkedQueue.addAll(Arrays.asList(2, 3, 4, 2, 1));
        // System.out.println(linkedQueue);

        // System.out.println(linkedQueue.removeFirst());
        // System.out.println(linkedQueue.removeLast());

        // System.out.println(linkedQueue.remove());
        // System.out.println(linkedQueue);

        Deque<String> deque = new LinkedList<>();
        deque.addFirst("ritesh");
        deque.addLast("vivek");
        deque.offer("ankit");
        deque.offerLast("rinky");
        deque.offerFirst("khushi");

        System.out.println(deque);

        // System.out.println(deque.peekLast());
        // System.out.println(deque.peekFirst());
        
        // System.out.println(deque);

        // System.out.println(deque.remove());
        // System.out.println(deque.removeFirst());
        // System.out.println(deque.removeLast());
        // System.out.println(deque.addFirst("ankit"));
        // deque.addFirst("ankit");
        // System.out.println(deque);


        // ArrayDeque<String> deque = new ArrayDeque<>();
        // boolean result = deque.add("ritesh");
        // deque.addAll(Arrays.asList("ritu", "vivek", "rinky"));
        // System.out.println(result);

        // System.out.println(deque);

        // System.out.println(deque.peekFirst());
        // System.out.println(deque.peekLast());

        // System.out.println(deque.removeFirst());
        // System.out.println(deque.removeLast());

        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("ritesh");
        stack.push("ritu");
        stack.push("vivek");

        stack.offer("ankit");
        
        System.out.println(stack);
        // System.out.println(stack.peek());
        // System.out.println(stack.peekFirst());

        
    }
}