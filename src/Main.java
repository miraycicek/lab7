public class Main {
    public static void main(String[] args) {
        Queue qA = new Queue();
        Queue qB = new Queue();

        System.out.println("1. ADD QUEUE (Enqueue)");
        qA.enqueue(10);
        qA.enqueue(20);
        qA.enqueue(30);

        qB.enqueue(10);
        qB.enqueue(20);
        qB.enqueue(30);

        System.out.println("\n Display Queues");
        System.out.print("Queue A: ");
        qA.display();
        System.out.print("Queue B: ");
        qB.display();

        System.out.println("\n2. DEQUEUE (Remove front element)");
        int removed = qA.dequeue();
        System.out.println("Removed element from A: " + removed);

        System.out.print("Queue A after dequeue: ");
        qA.display();

        System.out.println("\n 3. COMPARE QUEUES (areEqual)");
        System.out.println("Queue A == Queue B ? " + Queue.areEqual(qA, qB));
    }
}
