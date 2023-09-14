import java.util.Iterator;
import java.util.NoSuchElementException;

public class IncorrectQuestionsIterator implements Iterator<MultipleChoiceQuestion> {
    private LinkedNode<MultipleChoiceQuestion> next; //refers to a node in the singly linked
    // list of MultipleChoiceQuestion

    /**
     * Creates a new InCorrectQuizQuestionsIterator to start iterating through a singly linked list
     * storing MultipleChoiceQuestion elements
     * @param startNode pointer to the head of the singly linked list
     */
    public IncorrectQuestionsIterator(LinkedNode<MultipleChoiceQuestion> startNode){
        boolean found = false;
        if(startNode == null){
            next = null;
            return;
        }
        while(!found){
            if(!startNode.getData().isCorrect()){
                found = true;
            }
            else{
                startNode = startNode.getNext();
            }
        }
        next = startNode;
    }

    /**
     * Returns true if this iteration has more MultipleChoiceQuestion(s) answered incorrectly.
     * @return true if there are more incorrect MultipleChoiceQuestion(s) in this iteration
     */
    @Override
    public boolean hasNext() {
        LinkedNode<MultipleChoiceQuestion> origin = next;
        boolean found = false;
        while(!found){
            try {
                if (!next.getData().isCorrect()) {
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
     * Returns the next incorrect MultipleChoiceQuestion in this iteration
     * @returnthe next incorrect MultipleChoiceQuestion in this iteration
     * @throws NoSuchElementException with a descriptive error message if there are no more
     * incorrect questions in this iteration
     */
    @Override public MultipleChoiceQuestion next() throws NoSuchElementException{
        if(!hasNext()){
            throw new NoSuchElementException("There are no more incorrect questions in this "
                + "iteration.");
        }
        boolean found = false;
        MultipleChoiceQuestion current = next.getData();
        while(!found){
            try {
                current = next.getData();
                if (!current.isCorrect()) {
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
