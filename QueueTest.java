import student.TestCase;

public class QueueTest extends TestCase {
    private Queue queue;
    private Print_Job jobnum1;
    private Print_Job jobnum2;

    public void setUp() {
        queue = new Queue();
        jobnum1 = new Print_Job(4, "Madison", "Paper", 2);
        jobnum2 = new Print_Job(5, "Chris", "Presentation", 1);
    }


    public void testQueueEmpty() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertNull(queue.peek());
        assertNull(queue.dequeue());
    }


    public void testDequeue() {
        Queue queue = new Queue();
        Print_Job jobnum1 = new Print_Job(2, "Madison", "Essay", 2);
        Print_Job jobnum2 = new Print_Job(5, "Riley", "Notes", 1);

        queue.enqueue(jobnum1);
        queue.enqueue(jobnum2);

        assertEquals(jobnum1, queue.dequeue());
        assertEquals(jobnum2, queue.dequeue());
        assertTrue(queue.isEmpty());
    }


    public void testEnqueue() {
        queue.enqueue(jobnum1);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(jobnum1, queue.peek());

    }


    public void testEnqueueNull() {
        Exception exception = null;
        try {
            queue.enqueue(null);
        }
        catch (IllegalArgumentException e) {
            exception = e;
        }
        assertNotNull(exception);
    }


    public void testFirstInFirstOut() {
        queue.enqueue(jobnum1);
        queue.enqueue(jobnum2);
        assertEquals(jobnum1, queue.dequeue());
        assertEquals(jobnum2, queue.dequeue());
        assertTrue(queue.isEmpty());
    }


    public void testPeekEmpty() {
        assertNull(queue.peek());
        assertEquals(0, queue.size());
    }


    public void testEmptyDequeue() {

        assertNull(queue.dequeue());
        assertTrue(queue.isEmpty());
    }


    public void testSize() {
        assertEquals(0, queue.size());
        queue.enqueue(jobnum1);
        assertEquals(1, queue.size());
        queue.enqueue(jobnum2);
        assertEquals(2, queue.size());
        queue.dequeue();
        assertEquals(1, queue.size());
    }


    public void testPeekDoesNotRemove() {
        Queue queue = new Queue();
        Print_Job jobnum1 = new Print_Job(4, "Taylor", "Report", 2);

        queue.enqueue(jobnum1);

        assertEquals(jobnum1, queue.peek());
        assertEquals(1, queue.size());
    }


    public void testAfterDequeue() {
        Queue queue = new Queue();
        Print_Job jobnum1 = new Print_Job(2, "Alex", "Notes", 2);
        Print_Job jobnum2 = new Print_Job(3, "Sam", "Homework", 1);

        queue.enqueue(jobnum1);
        assertEquals(jobnum1, queue.dequeue());
        assertTrue(queue.isEmpty());

        queue.enqueue(jobnum2);
        assertEquals(jobnum2, queue.peek());
        assertEquals(1, queue.size());
    }
    public void testRepeatedEmptyOperations()
    {
        assertNull(queue.dequeue());
        assertNull(queue.dequeue());
        assertNull(queue.peek());

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());

        queue.enqueue(jobnum1);
        assertEquals(jobnum1, queue.dequeue());

        assertTrue(queue.isEmpty());
    }

    public void testOrderAfterChanges()
    {
        Print_Job job3 = new Print_Job(7, "Chris", "Homework", 1);

        queue.enqueue(jobnum1);
        queue.enqueue(jobnum2);

        assertEquals(jobnum1, queue.dequeue());

        queue.enqueue(job3);

        assertEquals(2, queue.size());
        assertEquals(jobnum2, queue.dequeue());
        assertEquals(job3, queue.dequeue());
        assertTrue(queue.isEmpty());

    }

    public void testPriorityOrder(){
        Queue queue= new Queue();

        Print_Job low= new Print_Job(2, "A", "Low", 1);
        Print_Job high= new Print_Job(2, "B", "High", 3);
        Print_Job normal= new Print_Job(2, "C", "Normal", 2);

        queue.enqueue(low);
        queue.enqueue(high);
        queue.enqueue(normal);

        assertEquals(high, queue.dequeue());
        assertEquals(normal, queue.dequeue());
        assertEquals(low, queue.dequeue());
}

    public void testSamePriorityOrder()
    {
        Queue queue= new Queue();
        Print_Job firstjob= new Print_Job(2, "A", "First", 3);
        Print_Job secondjob= new Print_Job(2, "B", "second", 3);
        queue.enqueue(firstjob);
        queue.enqueue(secondjob);

        assertEquals(firstjob, queue.dequeue());
        assertEquals(secondjob, queue.dequeue());
    }

    public void testPriorityEmptyQueue()
    {
        Queue queue= new Queue();
        assertNull(queue.dequeue());
        assertNull(queue.peek());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    public void testPriorityPeek()
    {
        Print_Job low= new Print_Job(2, "A", "Low", 1);
        Print_Job high= new Print_Job(2, "B", "High", 3);
        queue.enqueue(low);
        queue.enqueue(high);

        assertEquals(high, queue.peek());
        assertEquals(2, queue.size());
    }

    public void testPriorityRear()
    {
        Print_Job high= new Print_Job(2, "A", "High", 3);
        Print_Job normal= new Print_Job(2, "B", "Normal", 2);
        Print_Job low= new Print_Job(2, "C", "Low", 1);

        queue.enqueue(high);
        queue.enqueue(normal);
        queue.enqueue(low);

        assertEquals(3, queue.size());
        assertEquals(high, queue.dequeue());
        assertEquals(normal, queue.dequeue());
        assertEquals(low, queue.dequeue());
        assertTrue(queue.isEmpty());
    
    }


}