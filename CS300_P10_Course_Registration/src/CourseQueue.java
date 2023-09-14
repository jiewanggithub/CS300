//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: (descriptive title of the program making use of this file)
// Course: CS 300 Fall 2022
//
// Author: (Xuexuan Wang)
// Email: (xwang2568 @wisc.edu email address)
// Lecturer: (Mouna Kacem, Hobbes LeGault, or Jeff Nyhoff)
//
//
// Persons: (identify each by name and describe how they helped)
// Online Sources: (identify each by URL and describe how it helped)
//
///////////////////////////////////////////////////////////////////////////////

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Array-based heap implementation of a priority queue containing Courses. Guarantees the
 * max-heap invariant, so that the Course at the root should have the highest score, and all
 * children always have a score lower than or equal to their parent's.
 * <p>
 * The root of a non-empty queue is always at index 0 of this array-heap.
 */
public class CourseQueue implements Iterable<Course>, PriorityQueueADT<Course> {

    // data fields
    private Course[] queue; // array max-heap of courses representing this priority queue
    private int size;       // number of courses currently in this priority queue

    /**
     * Creates a new, empty CourseQueue with the given capacity
     *
     * @param capacity the capacity of this CourseQueue
     * @throws IllegalArgumentException if the capacity is not a positive integer
     */
    public CourseQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("the capacity must be a positive integer");
        }
        this.queue = new Course[capacity];
        this.size = 0;
    }

    /**
     * Returns a deep copy of this CourseQueue containing all of its elements in the same order.
     * This method does not return the deepest copy, meaning that you do not need to duplicate
     * courses. Only the instance of the heap (including the array and its size) will be duplicated.
     *
     * @return a deep copy of this CourseQueue, which has the same capacity and size as this queue.
     */
    public CourseQueue deepCopy() {
        CourseQueue toReturn = new CourseQueue(this.queue.length);
        toReturn.size = this.size;
        toReturn.queue = this.queue.clone();
        return toReturn;
    }

    /**
     * Returns an Iterator for this CourseQueue which proceeds from the highest-priority to the
     * lowest-priority Course in the queue. Note that this should be an iterator over a DEEP COPY
     * of this queue.
     *
     * @return an Iterator for this CourseQueue
     * @see CourseIterator
     */
    @Override public Iterator<Course> iterator() {
        return new CourseIterator(this);
    }

    ///////////////////////////// TODO: PRIORITY QUEUE METHODS //////////////////////////////////
    // Add the @Override annotation to these methods once this class implements PriorityQueueADT!

    /**
     * Checks whether this CourseQueue is empty
     *
     * @return {@code true} if this CourseQueue is empty
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Returns the size of this CourseQueue
     *
     * @return the size of this CourseQueue
     */
    public int size() {
        return this.size;
    }

    /**
     * Adds the given Course to this CourseQueue and use the percolateUp() method to
     * maintain max-heap invariant of CourseQueue. Courses should be compared using
     * the Course.compareTo() method.
     *
     * @param toAdd Course to add to this CourseQueue
     * @throws NullPointerException  if the given Course is null
     * @throws IllegalStateException with a descriptive error message if this CourseQueue is full
     */
    public void enqueue(Course toAdd) throws NullPointerException, IllegalStateException {
        if (toAdd == null) {
            throw new NullPointerException("Course toAdd is null.");
        }
        if (this.size == queue.length) {
            throw new IllegalStateException("Queue is full");
        }
        queue[size] = toAdd;
        size++;
        percolateUp(size - 1);
    }

    /**
     * Removes and returns the Course at the root of this CourseQueue, i.e. the Course
     * with the highest priority. Use the percolateDown() method to maintain max-heap invariant of
     * CourseQueue. Courses should be compared using the Course.compareTo() method.
     *
     * @return the Course in this CourseQueue with the highest priority
     * @throws NoSuchElementException with a descriptive error message if this CourseQueue is
     *                                empty
     */
    public Course dequeue() throws NoSuchElementException {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is a empty queue");
        }
        Course highPriority = queue[0];
        queue[0] = queue[size - 1];
        queue[size - 1] = null;
        size--;
        percolateDown(0);
        return highPriority;
    }

    /**
     * Returns the Course at the root of this CourseQueue, i.e. the Course with
     * the highest priority.
     *
     * @return the Course in this CourseQueue with the highest priority
     * @throws NoSuchElementException if this CourseQueue is empty
     */
    public Course peek() throws NoSuchElementException {
        if (isEmpty() || size() <= 0) {
            throw new NoSuchElementException("This queue is empty");
        }
        return queue[0];
    }

    ///////////////////////////// TODO: QUEUE HELPER METHODS //////////////////////////////////

    /**
     * This is a helper method to check whether or not there is a left child
     */
    private boolean hasLeftChild(int index) {
        if (2 * index + 1 < this.size) {
            return true;
        }
        return false;
    }

    /**
     * This is a helper method to check whether or not there is a Right child
     */
    private boolean hasRightChild(int index) {
        if (2 * index + 2 < this.size) {
            return true;
        }
        return false;
    }

    /**
     * This is a helper method to check whether or not there is a parent
     */
    private boolean hasParent(int index) {
        return (index - 1) / 2 >= 0;
    }

    /**
     * This is a helper method to swap two node
     */
    private void swap(int indexOne, int indexTwo) {
        Course temp = queue[indexOne];
        queue[indexOne] = queue[indexTwo];
        queue[indexTwo] = temp;
    }

    /**
     * Restores the max-heap invariant of a given subtree by percolating its root down the tree. If
     * the element at the given index does not violate the max-heap invariant (it is higher priority
     * than its children), then this method does not modify the heap.
     * <p>
     * Otherwise, if there is a heap violation, then swap the element with the correct child and
     * continue percolating the element down the heap.
     * <p>
     * This method may be implemented iteratively or recursively.
     *
     * @param index index of the element in the heap to percolate downwards
     * @throws IndexOutOfBoundsException if index is out of bounds - do not catch the exception
     */
    protected void percolateDown(int index) throws IndexOutOfBoundsException {
        while (hasLeftChild(index)) {
            int biggerChildIndex = 2 * index + 1;
            int rightChildIndex = 2 * index + 2;
            if (hasRightChild(index)
                && queue[rightChildIndex].compareTo(queue[biggerChildIndex]) > 0) {
                biggerChildIndex = rightChildIndex;
            }
            if (queue[index].compareTo(queue[biggerChildIndex]) < 0) {
                swap(index, biggerChildIndex);
            }
            index = biggerChildIndex;
        }
    }

    /**
     * Restores the max-heap invariant of the tree by percolating a leaf up the tree. If the element
     * at the given index does not violate the max-heap invariant (it is lower priority than its
     * parent), then this method does not modify the heap.
     * <p>
     * Otherwise, if there is a heap violation, swap the element with its parent and continue
     * percolating the element up the heap.
     * <p>
     * This method may be implemented iteratively or recursively.
     *
     * @param index index of the element in the heap to percolate upwards
     * @throws IndexOutOfBoundsException if index is out of bounds - do not catch the exception
     */
    protected void percolateUp(int index) throws IndexOutOfBoundsException {
        while (hasParent(index) && queue[(index - 1) / 2].compareTo(queue[index]) < 0) {
            swap((index - 1) / 2, index);
            index = (index - 1) / 2;
        }
    }

    ////////////////////////////// PROVIDED: TO STRING ////////////////////////////////////

    /**
     * Returns a String representing this CourseQueue, where each element (course) of the queue is
     * listed on a separate line, in order from the highest priority to the lowest priority.
     *
     * @return a String representing this CourseQueue
     * @author yiwei
     * @see Course#toString()
     * @see CourseIterator
     */
    @Override public String toString() {
        StringBuilder val = new StringBuilder();

        for (Course c : this) {
            val.append(c).append("\n");
        }

        return val.toString().trim();
    }

}
