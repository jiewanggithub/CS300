import java.util.Iterator;
import java.util.NoSuchElementException;

public class QuizQuestionsIterator implements Iterator<MultipleChoiceQuestion> {
    private LinkedNode<MultipleChoiceQuestion> next; //refers to a node in the singly linked
    // list of MultipleChoiceQuestion

    /**
     * Creates a new QuizQuestionsIterator to start iterating through a singly linked list
     * storing MultipleChoiceQuestion elements
     * @param startNode pointer to the head of the singly linked list
     */
    public QuizQuestionsIterator(LinkedNode<MultipleChoiceQuestion> startNode){
            next = startNode;
    }

    /**
     * Returns true if this iteration has more MultipleChoiceQuestion(s).
     * @return true if there are more MultipleChoiceQuestion(s) in this iteration
     */
    @Override
    public boolean hasNext(){
        return next != null;
    }

    /**
     * Returns the next MultipleChoiceQuestion in this iteration
     * @return the next MultipleChoiceQuestion in this iteration
     * @throws NoSuchElementException with a descriptive error message if there are no more
     * questions in this iteration
     */
    @Override
    public MultipleChoiceQuestion next() throws NoSuchElementException {
        if(!hasNext()){
            throw new NoSuchElementException("there are no more questions in the iteration.");
        }
        MultipleChoiceQuestion current = next.getData();
        next = next.getNext();
        return current;
    }
}
