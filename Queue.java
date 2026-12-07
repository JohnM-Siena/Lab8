/**
 * Implements a generic queue.
 * 
 * @author John Manuyag
 * @version 12/7/2026
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    public void enqueue(E element){
        if(head == null){
            head = new Node(element, null);
            tail = head;
        }
        else{
            Node<E> oldNode = tail;
            tail = new Node(element, null);
            oldNode.next = tail;
            tail.previous = oldNode;
        }
    }
    
    public E getFront(){
        E toReturn;
        
        if(head == null){
            toReturn = null;
        }
        else{
            toReturn = head.value;
        }
        
        return toReturn;
    }
    
    public boolean isEmpty(){
        return head == null ? true : false;
    }
    
    public void clear(){
        head = null;
        tail = null;
    }
    
    public E dequeue(){
        E toReturn = head.value;
        
        head = head.next;
        
        return toReturn;
    }
    
    @Override
    public String toString(){
        StringBuilder toReturn = new StringBuilder();    
        
        Node<E> finger = head;
        
        while(finger != null){
            toReturn.append(finger.value.toString());
            if(finger.next != null){
                toReturn.append(" ");
            }
            finger = finger.next;
        }
        
        return toReturn.toString();
    }
}
