public class LinkedNode<T> {
    //data:a private instance field of the generic type.
    private T data;
    //a private instance field of type LinkedNode<T>,which indicates the next node in the list.
    private LinkedNode<T> next;

    //initializes the data field and leaves next null
    public LinkedNode(T data) {
        this.data = data;
        this.next = null;
    }

    //initializes both data and next fields
    public LinkedNode(T data, LinkedNode<T> next) {
        this.data = data;
        this.next = next;

    }

    public LinkedNode<T> getNext() {
        return this.next;
    }

    public T getData() {
        return this.data;
    }

    @Override
    public String toString() {
        return getData().toString();
    }

    public void setNext(LinkedNode<T> next) {
        this.next = next;
    }
}
