//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    P09
// Course:   CS 300 Fall 2022
//
// Author:   Shuyi Li
// Email:    sli857@wisc.edu
// Lecturer: Mouna Kacem
//
////////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
////
//// Partner Name:    Xuexuan Wang
//// Partner Email:   xwang2568@wisc.edu
//// Partner Lecturer's Name: Mouna Kacem
////
//// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
////   __x_ Write-up states that pair programming is allowed for this assignment.
////   __x_ We have both read and understand the course Pair Programming Policy.
////   __x_ We have registered our team prior to the team registration deadline.
////
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////


import java.util.NoSuchElementException;

/**
 * This class implements a ChugidexStorage as a Binary Search Tree.
 * <p>
 * Notes: 1) You may NOT use any arrays or Collections objects (ArrayLists, etc) in this class. 2)
 * You may NOT use any loops (for, while, etc) in this class. Recursive strategies only.
 */
public class ChugiTree implements ChugidexStorage {

    /**
     * The root of this ChugiTree. Set to null when tree is empty.
     */
    private BSTNode<Chugimon> root;

    /**
     * The size of this ChugiTree (total number of Chugimon stored in this BST)
     */
    private int size;

    /**
     * Constructor for Chugitree. Should set size to 0 and root to null.
     */
    public ChugiTree() {
        this.root = null;
        this.size = 0;
    }

    /**
     * Getter method for the Chugimon at the root of this BST.
     *
     * @return the root of the BST.
     */
    public Chugimon getRoot() {
        return this.root.getData(); // default return statement
    }

    /**
     * A method for determining whether this ChugiTree is a valid BST. In order to be a valid BST,
     * the following must be true: For every internal (non-leaf) node X of a binary tree, all the
     * values in the node's left subtree are less than the value in X, and all the values in the
     * node's right subtree are greater than the value in X.
     *
     * @return true if this ChugiTree is a valid BST, false otherwise
     */
    public boolean isValidBST() {
        return isValidBSTHelper(root);
    }

    /**
     * A helper method for determining whether this ChugiTree is a valid BST. In order to be a valid
     * BST, the following must be true: For every internal (non-leaf) node X of a binary tree, all
     * the values in the node's left subtree are less than the value in X, and all the values in the
     * node's right subtree are greater than the value in X.
     *
     * @param node The root of the BST.
     * @return true if the binary tree rooted at node is a BST, false otherwise
     */
    public static boolean isValidBSTHelper(BSTNode<Chugimon> node) {
        if (node == null)
            return true;

        if (node.getRight() == null && node.getLeft() == null) {
            return true;
        }
        return isValidBSTHelper2(node, null, null);
    }

    /**
     * A helper method for determining whether this ChugiTree is a valid BST. In order to be a valid
     * BST, the following must be true: For every internal (non-leaf) node X of a binary tree, all
     * the values in the node's left subtree are less than the value in X, and all the values in the
     * node's right subtree are greater than the value in X.
     *
     * @param node The root of the BST.
     * @param low
     * @param high
     * @return true if the binary tree rooted at node is a BST, false otherwise
     */
    private static Boolean isValidBSTHelper2(BSTNode<Chugimon> node, Chugimon low, Chugimon high) {
        if (node == null)
            return true;

        if ((low != null && node.getData().compareTo(low) <= 0)
            || (high != null && node.getData().compareTo(high) >= 0)) {
            return false;
        }
        boolean result = isValidBSTHelper2(node.getLeft(), low, node.getData())
            && isValidBSTHelper2(node.getRight(), node.getData(), high);
        return result;
    }


    /**
     * Checks whether this ChugiTree is empty or not
     *
     * @return true if this tree is empty, false otherwise
     */
    @Override public boolean isEmpty() {
        if (size == 0 || root.getData() == null) {
            return true;
        }
        return false; // default return statement
    }

    /**
     * Gets the size of this ChugiTree
     *
     * @return the total number of Chugimons stored in this tree
     */
    @Override public int size() {
        return this.size;
    }

    /**
     * Returns a String representation of all the Chugimons stored within this ChugiTree in the
     * increasing order with respect to the result of Chugimon.compareTo() method. The string should
     * be a comma-separated list of all the Chugimon toString() values. No spaces are expected to be
     * in the resulting string. No comma should be at the end of the resulting string. For
     * instance,
     * <p>
     * "nameOne#12.25,nameTwo#12.56,nameTwo#89.27"
     *
     * @return a string containing all of the Chugimon, in the increasing order. Returns an empty
     * string "" if this BST is empty.
     */
    @Override public String toString() {
        return toStringHelper(root);
    }

    /**
     * Recursive helper method which returns a String representation of the ChugiTree rooted at
     * node. An example of the String representation of the contents of a ChugiTree storing three
     * Chugimons is provided in the description of the above toString() method.
     *
     * @param node references the root of a subtree
     * @return a String representation of all the Chugimons stored in the sub-tree rooted at node in
     * increasing order. Returns an empty String "" if current is null.
     */
    protected static String toStringHelper(BSTNode<Chugimon> node) {
        if (node == null) {
            return "";
        }
        String output = "";
        if (node.getLeft() != null) {
            output += toStringHelper(node.getLeft()) + ",";
        }
        output += node.getData() + ",";

        if (node.getRight() != null) {
            output += toStringHelper(node.getRight()) + ",";
        }
        return output.substring(0, output.length() - 1);
    }

    /**
     * Adds a new Chugimon to this ChugiTree. Duplicate Chugimons are NOT allowed.
     *
     * @param newChugimon Chugimon to add to this ChugiTree
     * @return true if if the newChugimon was successfully added to the ChugiTree, false if a match
     * with newChugimon is already present in the tree.
     * @throws IllegalArgumentException with a descriptive error message if newChugimon is null.
     */
    @Override public boolean add(Chugimon newChugimon) {
        if (newChugimon == null)
            throw new NullPointerException("This BST cannot store null references.");

        try{
            BSTNode<Chugimon> newNode = new BSTNode<>(newChugimon);
            if (root == null) {
                root = newNode;
                size++;
                return true;
            } else {
                boolean returnValue = addHelper(newChugimon, root);
                if (returnValue)
                    size++;
                return returnValue;
            }
        }catch(NullPointerException e){
            throw new IllegalArgumentException("newChugimon is null");
        }

    }

    /**
     * Recursive helper method to insert a new Chugimon to a Pokedex rooted at node.
     *
     * @param node        The "root" of the subtree we are inserting the new Chugimon into.
     * @param newChugimon The Chugimon to be added to a BST rooted at node. We assume that
     *                    newChugimon is NOT null.
     * @return true if the newChugimon was successfully added to the ChugiTree, false if a match
     * with newChugimon is already present in the subtree rooted at node.
     */
    protected static boolean addHelper(Chugimon newChugimon, BSTNode<Chugimon> node) {
        BSTNode<Chugimon> newNode = new BSTNode<>(newChugimon);
        int compare = newChugimon.compareTo(node.getData());

        if (compare == 0) {
            return false;
        } else if (compare < 0) {
            if (node.getLeft() == null) {
                node.setLeft(newNode);
                return true;
            } else {
                return addHelper(newChugimon, node.getLeft());
            }
        } else {
            if (node.getRight() == null) {
                node.setRight(newNode);
                return true;
            } else {
                return addHelper(newChugimon, node.getRight());
            }
        }
    }

    /**
     * Searches a Chugimon given its first and second identifiers.
     *
     * @param firstId  First identifier of the Chugimon to find
     * @param secondId Second identifier of the Chugimon to find
     * @return the matching Chugimon if match found, null otherwise.
     */
    @Override public Chugimon lookup(int firstId, int secondId) {
        if (root == null) {
            return null;
        }
        Chugimon lookup = new Chugimon(firstId, secondId);
        return lookupHelper(lookup, root);
    }

    /**
     * Recursive helper method to search and return a match with a given Chugimon in the subtree
     * rooted at node, if present.
     *
     * @param toFind a Chugimon to be searched in the BST rooted at node. We assume that toFind is
     *               NOT null.
     * @param node   "root" of the subtree we are checking whether it contains a match to target.
     * @return a reference to the matching Chugimon if found, null otherwise.
     */
    protected static Chugimon lookupHelper(Chugimon toFind, BSTNode<Chugimon> node) {
        if (node == null) {
            return null;
        } else {
            int compare = toFind.compareTo(node.getData());
            if (compare < 0) {
                return lookupHelper(toFind, node.getLeft());
            } else if (compare > 0) {
                return lookupHelper(toFind, node.getRight());
            } else {
                return node.getData();
            }
        }
    }

    /**
     * Computes and returns the height of this BST, counting the number of NODES from root to the
     * deepest leaf.
     *
     * @return the height of this Binary Search Tree
     */
    public int height() {
        return heightHelper(root);
    }

    /**
     * Recursive helper method that computes the height of the subtree rooted at node counting the
     * number of nodes and NOT the number of edges from node to the deepest leaf
     *
     * @param node root of a subtree
     * @return height of the subtree rooted at node
     */
    protected static int heightHelper(BSTNode<Chugimon> node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = heightHelper(node.getLeft());
        int rightHeight = heightHelper(node.getRight());

        return 1 + Math.max(leftHeight, rightHeight);
    }

    /**
     * Recursive method to find and return the first Chugimon, in the increasing order, within this
     * ChugiTree (meaning the smallest element stored in the tree).
     *
     * @return the first element in the increasing order of this BST, and null if the tree is empty.
     */
    @Override public Chugimon getFirst() {
        return getFirstHelper(root);
    }

    /**
     * Recursive helper method for getFirst().
     *
     * @param root the node from which to find the the minimum node
     * @return the minimum element in the increasing order from the node <b>root</b>
     */
    protected static Chugimon getFirstHelper(BSTNode<Chugimon> root) {
        if(root.getLeft() == null){
            return root.getData();
        }
        else{
            return getFirstHelper(root.getLeft());
        }
    }

    /**
     * Recursive method to find and return the last Chugimon, in the increasing order, within this
     * ChugiTree (meaning the greatest element stored in the tree).
     *
     * @return the last element in the increasing order of this BST, and null if the tree is empty.
     */
    @Override public Chugimon getLast() {
        return getLastHelper(root);
    }

    /**
     * Recursive helper method for getLast().
     *
     * @param root the node from which to find the the maximum node
     * @return the maximum element in the increasing order from the node <b>root</b>
     */
    protected static Chugimon getLastHelper(BSTNode<Chugimon> root) {
        if(root.getRight() == null){
            return root.getData();
        }
        else{
            return getLastHelper(root.getRight());
        }
    }

    /**
     * Recursive method to get the number of Chugimon with a primary or secondary type of the
     * specified type, stored in this ChugiTree.
     *
     * @param chugiType the type of Chugimons to count. We assume that chugiType is NOT null.
     * @return the number of all the Chugimon objects with a primary or secondary type of the
     * specified type stored in this ChugiTree.
     */
    public int countType(ChugiType chugiType) {
        return countTypeHelper(chugiType,root);
    }

    /**
     * This recursive helper method get the number of Chugimon with a primary or secondary type of
     * the specified tye,s tored in this ChugiTree
     * @param chugiType he type of Chugimons to count. We assume that chugiType is NOT null.
     *      * @return the number of all the Chugimon objects with a primary or secondary type of the
     *      * specified type stored in this ChugiTree.
     * @param root the tree root
     * @return
     */
    private static int countTypeHelper(ChugiType chugiType,BSTNode<Chugimon> root){
        int count = 0;
        BSTNode<Chugimon> first = root;

        if(chugiType == first.getData().getPrimaryType() ||
            chugiType == first.getData().getSecondaryType()){
            count++;
        }

        if(first.getLeft() != null) {
            count += countTypeHelper(chugiType, first.getLeft());
        }
        if(first.getRight() != null) {
            count += countTypeHelper(chugiType, first.getRight());
        }
        return count;
    }

    /**
     * Finds and returns the in-order successor of a specified Chugimon in this ChugiTree
     *
     * @param chugi the Chugimon to find its successor
     * @return the in-order successor of a specified Chugimon in this ChugiTree
     * @throws IllegalArgumentException with a descriptive error message if
     *                                  <b>chugi</b> is null
     * @throws NoSuchElementException   with a descriptive error message if the Chugimon provided as
     *                                  input has no in-order successor in this ChugiTree.
     */
    @Override public Chugimon next(Chugimon chugi) {
        return nextHelper(chugi, root, null);
    }

    /**
     * Recursive helper method to find and return the next Chugimon in the tree rooted at node.
     *
     * @param chugi a Chugimon to search its in-order successor. We assume that
     *              <b>chugi</b> is NOT
     *              null.
     * @param node  "root" of a subtree storing Chugimon objects
     * @param next  a BSTNode which stores a potentional candidate for next node
     * @return the next Chugimon in the tree rooted at node.
     * @throws NoSuchElementException with a descriptive error message if the Chugimon provided as
     *                                input has no in-order successor in the subtree rooted at
     *                                node.
     */
    protected static Chugimon nextHelper(Chugimon chugi, BSTNode<Chugimon> node, BSTNode next) {
        // TODO: Implement this method.
        // Hint: you will need to use getFirstHelper in this method. Below are
        // additional hints.

        // base case: node is null

        // recursive cases:
        // (1) if chugi is found and if the right child is not null, use getFirstHelper
        // to find and
        // return the next chugimon. It should be the left most child of the right
        // subtree

        // (2) if chugi is less than the Chugimon at node, set next as the root node and
        // search
        // recursively into the left subtree
        if (node == null) {
            throw new NoSuchElementException("No in-order predecessor in the subtree rooted" +
                " at node found for the Chugimon provided.");
        }
        if (chugi.compareTo(node.getData()) < 0) {
            next = node; // set next to the toot node
            return nextHelper(chugi, node.getLeft(), next);// node edit to next

        }
        else if (chugi.compareTo(node.getData()) > 0) {

            return nextHelper(chugi, node.getRight(), next);//node edit to next

        }
        else {

            if (node.getRight() != null) {
                return getFirstHelper(node.getRight());
            } else {
                if (next != null)
                    return (Chugimon) next.getData();
                else
                    return null;
            }
        }
    }

    /**
     * Finds and returns the in-order predecessor of a specified Chugimon in this ChugiTree
     *
     * @param chugi the Chugimon to find its predecessor
     * @return the in-order predecessor of a specified Chugimon in this ChugiTree.
     * @throws IllegalArgumentException with a descriptive error message if
     *                                  <b>chugi</b> is null
     * @throws NoSuchElementException   if there is no Chugimon directly before the provided
     *                                  Chugimon
     */
    @Override public Chugimon previous(Chugimon chugi) {
        return previousHelper(chugi, root, null);
    }

    /**
     * Recursive helper method to find and return the previous Chugimon in the tree rooted at node.
     *
     * @param chugi a Chugimon to search its in-order predecessor. We assume that
     *              <b>chugi</b> is NOT
     *              null.
     * @param node  "root" of a subtree storing Chugimon objects
     * @param prev  a BSTNode which stores a potentional candidate for previous node
     * @return the previous Chugimon in the tree rooted at node.
     * @throws NoSuchElementException with a descriptive error message if the Chugimon provided as
     *                                input has no in-order predecessor in the subtree rooted at
     *                                node.
     */
    protected static Chugimon previousHelper(Chugimon chugi, BSTNode<Chugimon> node,
        BSTNode<Chugimon> prev) {
        // TODO Implement this method.
        // Hint: you will need to use getLastHelper in this method. Below are more
        // hints.

        // base case: node is null

        // recursive cases:
        // (1) if chugi is found and if the left child is not null, use getLastHelper to
        // find and return
        // the previous chugimon. It should be the right most child of the left subtree

        // (2) if chugi is greater than the Chugimon at node, set prev as the root node
        // and search
        // recursively into the right subtree

        if (node == null) {
            throw new NoSuchElementException("No in-order predecessor in the subtree rooted" +
                " at node found for the Chugimon provided.");
        }
        if (chugi.compareTo(node.getData()) < 0) {

            return previousHelper(chugi, node.getLeft(), prev);

        } else if (chugi.compareTo(node.getData()) > 0) {
            prev = node; //set prev to node
            return previousHelper(chugi, node.getRight(), prev);//node to prev

        } else {

            if (node.getLeft() != null) {
                return getLastHelper(node.getLeft());
            } else {
                if (prev != null)
                    return (Chugimon) prev.getData();
                else
                    return null;
            }
        }
    }

    /**
     * Deletes a specific Chugimon from this ChugiTree.
     *
     * @param chugi the Chugimon to delete
     * @return true if the specific Chugimon is successfully deleted, false if no match found with
     * any Chugimon in this tree.
     * @throws IllegalArgumentException with a descriptive error message if
     *                                  <b>chugi</b> is null
     */
    @Override public boolean delete(Chugimon chugi) {
        // TODO Implement this method.

        if (chugi == null) {
            throw new IllegalArgumentException("Chugi is null.");
        }
        if (deleteChugimonHelper(chugi, root) != null) {
            size--;
            return true;
        }
        return false;
    }

    /**
     * Recursive helper method to search and delete a specific Chugimon from the BST rooted at node
     *
     * @param target a reference to a Chugimon to delete from the BST rooted at node. We assume that
     *               target is NOT null.
     * @param node   "root" of the subtree we are checking whether it contains a match with the
     *               target Chugimon.
     * @return the new "root" of the subtree we are checking after trying to remove target
     * @throws NoSuchElementException with a descriptive error message if there is no Chugimon
     *                                matching target in the BST rooted at <b>node</b>
     */
    protected static BSTNode<Chugimon> deleteChugimonHelper(Chugimon target,
        BSTNode<Chugimon> node) {
        if (node == null)
            throw new NoSuchElementException("There is no Chugimon matching target " +
                "in the BST rooted at node.");

        BSTNode<Chugimon> found = null;
        if (target.compareTo(node.getData()) == -1) {
            node.setLeft(deleteChugimonHelper(target, node.getLeft()));
            return node;
        }
        else if (target.compareTo(node.getData()) == 1) {
            node.setRight(deleteChugimonHelper(target, node.getRight()));
            return node;
        }
        else {//target found, == 0
            if (node.getLeft() == null && node.getRight() == null) { //case 1
                found =node;
                node = null;//++ delete the node
                return found;//return the node we found
            }else { // case 2 and 3
                if (node.getLeft() == null) {
                    found =node;
                    node = node.getRight();//++ delete the node
                    return found;
                }
                else if (node.getRight() == null) {// case 2
                    found =node;
                    node = node.getLeft();//++ delete the node
                    return found;
                }
                else {// case 3
                    found =node;
                    BSTNode<Chugimon> successor = new BSTNode<Chugimon>(getFirstHelper(node.getRight()));
                    deleteChugimonHelper(successor.getData(),node.getRight());
                    node = successor;
                    node.setLeft(found.getLeft());
                    node.setRight(found.getRight());
                    return found;
                }
            }
        }
    }
}
