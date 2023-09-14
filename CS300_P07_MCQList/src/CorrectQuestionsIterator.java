import java.util.Iterator;
import java.util.NoSuchElementException;

public class CorrectQuestionsIterator implements Iterator<MultipleChoiceQuestion> {
    private LinkedNode<MultipleChoiceQuestion> next; //refers to a node in the singly linked
    // list of MultipleChoiceQuestion

    /**
     * Creates a new CorrectQuizQuestionsIterator to start iterating through a singly linked list
     * storing MultipleChoiceQuestion elements
     * @param startNode pointer to the head of the singly linked list
     */
    public CorrectQuestionsIterator(LinkedNode<MultipleChoiceQuestion> startNode){
        boolean found = false;
        if(startNode == null){
            next = null;
            return;
        }
        while(!found){
            if(startNode.getData().isCorrect()){
                found = true;
            }
            else{
                startNode = startNode.getNext();
            }
        }
        next = startNode;
    }

    /**
     * Returns true if this iteration has more MultipleChoiceQuestion(s) answered correctly.
     * @return true if there are more correct MultipleChoiceQuestion(s) in this iteration
     */
    @Override
    public boolean hasNext() {
        LinkedNode<MultipleChoiceQuestion> origin = next;
        boolean found = false;
        while(!found){
            try {
                if (next.getData().isCorrect()) {
                    found = true;
                }
                next = next.getNext();

            }
            catch(NullPointerException e){
                break;
            }
        }
        next = origin;
        return found;
    }

    /**
     * Returns the next correct MultipleChoiceQuestion in this iteration
     * @return the next correct MultipleChoiceQuestion in this iteration
     * @throws NoSuchElementException with a descriptive error message if there are no more
     * correct questions in this iteration
     */
    @Override
    public MultipleChoiceQuestion next() throws NoSuchElementException {
        if(!hasNext()){
            throw new NoSuchElementException("There are no more correct questions in this "
                + "iteration.");
        }

        boolean found = false;
        MultipleChoiceQuestion current = next.getData();

        while(!found){
            try {
                current = next.getData();
                if (current.isCorrect()) {
                    found = true;
                }
                next = next.getNext();
            }
            catch(NullPointerException e){
                break;
            }
        }
        return current;
    }
}
