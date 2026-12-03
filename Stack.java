package Lab8;

/**
 * Implements a generic stack.  
 * 
 * @author John Manuyag
 * @version 12/2/2026
 */
public class Stack<E> implements StackInterface<E> {
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    public void push(E element){
        //Empty Stack
        if(head == null){
            head = new Node(element, null);
        }
        //At least one element, add to head
        else{
            //Must use copy
            Node<E> oldHead = new Node<E>(head.value, head.next);
            head = new Node<E>(element, oldHead);
        }
    }
    
    public E pop() throws NullPointerException{
        if(head == null){
            throw new NullPointerException("Stack is empty");
        }
        else{
            //Get top stack
            E top = head.value;
            
            //Remove from Stack
            head = head.next;
          
            return top; 
        }
    }
    
    public E peek() throws NullPointerException{
        E top;
        if (head == null){
            top = null;
        }
        else{
            top = head.value;
        }
        return top;
    }
    
    public boolean isEmpty(){
        boolean isEmpty = false;
        
        if(head == null){
            isEmpty = true;
        }
        
        return isEmpty;
    }
    
    public void clear(){
        head = null;
    }
    
    public int search(Object obj){
        int pos = -1;
        
        if (head != null){
            boolean found = false;
            Node<E> finger = head;
            pos = 1;
            
            while(!found && finger != null){
                if(finger.value.equals(obj)){
                    found = true;
                }
                else{
                    finger = finger.next;
                    pos++;
                }
            }
            
            if(!found){
                pos = -1;
            }
        }
        
        return pos;
    }
    
    public String toString(){
        StringBuilder toReturn = new StringBuilder();
        
        if(head != null){
            Node<E> finger = head;
            
            while(finger != null){
                toReturn.append(finger.value.toString());
                
                if(finger.next != null){
                    toReturn.append(" ");
                }
                
                finger = finger.next;
            }
        }
        
        return toReturn.toString();
    }
}
