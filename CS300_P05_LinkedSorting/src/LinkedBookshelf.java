public class LinkedBookshelf {
    private LinkedNode<Book> front;
    private LinkedNode<Book> back;
    private int size;
    private Attribute sortedBy;

    // constructor
    public LinkedBookshelf() {
        this.sortedBy = Attribute.ID;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        if (front == back && front == null && back == null) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String strResult = "";
        LinkedNode<Book> curNode = front;
        while (curNode != null) {
            strResult += curNode.getData().toString() + "\n";
            curNode = curNode.getNext();
        }
        return this.sortedBy + "\n" + strResult;
    }

    public LinkedNode<Book> getNode(int index) {
        if (index < 0 || index > size() - 1)
            throw new IndexOutOfBoundsException("Index is not in the range");
        if (index == 0) {
            return front;
        }
        LinkedNode<Book> curNode = front;
        int currentIndex = 0;
        while (currentIndex < index) {
            curNode = curNode.getNext();
            currentIndex++;
        }
        return curNode;
    }

    public Book get(int index) {
        if (index < 0 || index > size() - 1)
            throw new IndexOutOfBoundsException("Index is not in the range");

        return getNode(index).getData();
    }

    public Book getFirst(){
        return this.front.getData();
    }

    public Book getLast() {
        return this.back.getData();
    }

    public void clear() {
        this.front = null;
        this.back = null;
        this.size = 0;
    }

    public void appendBook(Book toAdd) {
        LinkedNode<Book> newAdd = new LinkedNode(toAdd);
        if (isEmpty()) {
            front = newAdd;
        } else {
            back.setNext(newAdd);
        }
        back = newAdd;
        size++;
    }

    public void insertBook(Book toAdd) {
        LinkedNode<Book> newInsert = new LinkedNode(toAdd);
        // front is null
        if (isEmpty()) {
            front = newInsert;
            back = newInsert;
        } else if (toAdd.compareTo(front.getData(), sortedBy) < 0) {
            newInsert.setNext(front);
            front = newInsert;

        } else if (toAdd.compareTo(back.getData(), sortedBy) > 0) {
            back.setNext(newInsert);
            back = newInsert;
        } else {
            LinkedNode<Book> preCurNode = front;
            LinkedNode<Book> curNode = front;
            Book compareData = front.getData();
            while (toAdd.compareTo(compareData, sortedBy) > 0) {
                preCurNode = curNode;
                curNode = curNode.getNext();
                compareData = curNode.getData();
            }
            preCurNode.setNext(newInsert);
            newInsert.setNext(curNode);

        }


    }

    public static void sort(LinkedBookshelf b, Attribute sortedBy) {
        b.sortedBy = sortedBy;
        if (b.front != null && b.back != null && b.size() != 1 && b.size() != 0) {
            LinkedNode<Book> current = b.front;
            LinkedBookshelf sortedShelf = new LinkedBookshelf();
            sortedShelf.sortedBy = sortedBy;
            sortedShelf.front = new LinkedNode<Book>(b.front.getData());
            sortedShelf.back = sortedShelf.front;
            while (current != null) {
                sortedShelf.insertBook(current.getData());
                current = current.getNext();
            }
            b.clear();
            b.front = sortedShelf.front;
            b.back = sortedShelf.back;
            b.size = sortedShelf.size;

        }

    }
}