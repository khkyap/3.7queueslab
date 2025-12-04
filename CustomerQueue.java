class Node
{
    public CustomerRecord value;
    public Node next;

    public Node(CustomerRecord val)
    {
        this.value = val;
        this.next = null;
    }

    public void setValue(CustomerRecord val)
    {
        this.value = val;
    }
    public CustomerRecord getValue()
    {
        return value;
    }

    public void setNext(Node next)
    {
        this.next = next;
    }

    public Node getNext()
    {
        return next;
    }
}

public class CustomerQueue implements Queue<CustomerRecord> {

    private int size;
    private Node head;
    private Node rear;

    public CustomerQueue()
    {
        head = null;
        rear = null;
        size = 0;
    }

    @Override
    public void enqueue(CustomerRecord obj) {
        Node input = new Node(obj);
        if (head == null){
            head = input;
            rear = input;
        }
        else
        {
            rear.setNext(input);
            rear = input;
        }
        size++;
    }

    @Override
    public CustomerRecord dequeue() {
        if (isEmpty()){
            throw new IllegalStateException();
        }
        CustomerRecord dequeued = head.getValue();
        head = head.getNext();
        size--;

        if (head == null){
            rear = null;
        }

        return dequeued;
    }

    @Override
    public CustomerRecord peekFront() {
        if (isEmpty()){
            throw new IllegalStateException();
        }
        return head.getValue();
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        head = null;
        rear = null;
        size = 0;
    }

    @Override
    public String toString(){
        if (isEmpty()){
            return "front --> [] <-- rear (empty)";
        }
        Node current = head;
        String output = "front --> [";
        while (current != null){
            output += current.getValue();
            current = current.getNext();
            if (current != null){
                output += ", ";
            }
        }
        output += "] <-- rear";
        return output;
    }
}