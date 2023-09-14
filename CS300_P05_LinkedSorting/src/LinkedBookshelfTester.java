//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    (P05 Linked Sorting)
// Course:   CS 300 Summer 2022
//
// Author:   (Jie Wang)
// Email:    (jwang2585@wisc.edu email address)
// Lecturer: (Michelle Jensen)
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:    (Sirui Li)
// Partner Email:   (sli869@wisc.edu)
// Partner Lecturer's Name: (Michelle Jensen)
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   __yes_ Write-up states that pair programming is allowed for this assignment.
//   __yes We have both read and understand the course Pair Programming Policy.
//   __yes_ We have registered our team prior to the team registration deadline.
///////////////////////////////////////////////////////////////////////////////

/**
 * This is a tester of the LinkedBookshelf. This class will test several methods including getNode()
 * ,clear(), and sortBook(). The runAllTests method will check whether there is some tester method
 * return false, if it exists, this method will return false to notify something wrong there.
 *
 * @author Jie Wang
 * @author Sirui Li
 */
public class LinkedBookshelfTester {
    /**
     * This is a tester method of getNode() in the LinkedBookshelf class. This tester will check
     * whether the newly created node has the data as we expected.
     *
     * @return false if the method goes wrong return unexpected value or data. Return true if all
     * different tester block don't return false;
     */
    public static boolean testLinkedNode() {
        {
            String data = "book";
            LinkedNode test = new LinkedNode(data);
            if (!test.getData().equals(data) || test.getNext() != null) {
                return false;
            }

        }
        {
            String data = "data";
            LinkedNode test = new LinkedNode(data);
            LinkedNode test2 = new LinkedNode(data);
            test.setNext(test2);
            if (!test.getData().equals(data) || test.getNext() == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * This is a tester method of clear() in the LinkedBookshelf class. This tester will check
     * whether the clear() will clear all books in the shelf.
     *
     * @return false if the method goes wrong and does not clear the bookshelf. Return true if all
     * different tester block don't return false;
     */
    public static boolean testClear() {

        {   // Test: no book in the shelf

            LinkedBookshelf test = new LinkedBookshelf();
            int expectedSizeAfterClear = 0;
            test.clear();
            try {
                if (test.getFirst() != null || test.getLast() != null || expectedSizeAfterClear
                        != test.size()) {
                    return false;
                }
            } catch (NullPointerException e) {

            }

        }
        {   // Test: 1 book in the shelf

            LinkedBookshelf test = new LinkedBookshelf();
            Book addTo = new Book("title", 2000);
            test.appendBook(addTo);
            int expectedSizeAfterClear = 0;
            test.clear();
            try {
                if (expectedSizeAfterClear != test.size() || test.getFirst() != null ||
                        test.getLast() != null) {
                    return false;
                }
            } catch (NullPointerException e) {

            }

        }
        return true;
    }

    public static boolean testAddBooks() {
        {   // Test: empty shelf
            try {
                Book.resetGenerator();
                int expectedSizeAfterAppend = 1;
                Book expectedFirst = new Book("test 1", 10);
                Book expectedBack = new Book("test 1", 10);
                LinkedBookshelf test = new LinkedBookshelf();
                Book bookAdd = new Book("test 1", 10);
                test.appendBook(bookAdd);
                if (expectedSizeAfterAppend != test.size()
                        || expectedFirst.getPageCount() != test.getFirst().getPageCount()
                        || expectedBack.getPageCount() != test.getLast().getPageCount()
                        || !expectedFirst.getAuthor().equals(test.getFirst().getAuthor())
                        || !expectedBack.getAuthor().equals(test.getLast().getAuthor())
                        || !expectedFirst.getTitle().equals(test.getFirst().getTitle())
                        || !expectedBack.getTitle().equals(test.getLast().getTitle())) {
                    return false;
                }
            } catch (Exception e) {
            }
        }
        {   // Test: only one book in the shelf before appending new one
            try {
                Book.resetGenerator();
                Book expectedFirst = new Book("2r2", 2222);
                Book expectedBack = new Book("la", 10);
                int expectedSizeAfterAppend = 2;

                LinkedBookshelf test = new LinkedBookshelf();
                Book head = new Book("2r2", 2222);
                Book bookAdd = new Book("la", 10);
                test.appendBook(head);
                test.appendBook(bookAdd);
                if (expectedSizeAfterAppend != test.size()
                        || expectedFirst.getPageCount() != test.getFirst().getPageCount()
                        || expectedBack.getPageCount() != test.getLast().getPageCount()
                        || !expectedFirst.getAuthor().equals(test.getFirst().getAuthor())
                        || !expectedBack.getAuthor().equals(test.getLast().getAuthor())
                        || !expectedFirst.getTitle().equals(test.getFirst().getTitle())
                        || !expectedBack.getTitle().equals(test.getLast().getTitle())) {
                    return false;
                }
            } catch (Exception e) {
            }

        }
        {   // Test: only two book in the shelf before appending new one
            try {
                Book.resetGenerator();
                Book expectedFirst = new Book("2r2", 2222);
                Book expectedBack = new Book("22f", 22, "w", "j");
                int expectedSizeAfterAppend = 3;

                LinkedBookshelf test = new LinkedBookshelf();
                Book head = new Book("2r2", 2222);
                Book second = new Book("la", 10);
                Book add = new Book("22f", 22, "w", "j");
                test.appendBook(head);
                test.appendBook(second);
                test.appendBook(add);
                if (expectedSizeAfterAppend != test.size()
                        || expectedFirst.getPageCount() != test.getFirst().getPageCount()
                        || expectedBack.getPageCount() != test.getLast().getPageCount()
                        || !expectedFirst.getAuthor().equals(test.getFirst().getAuthor())
                        || !expectedBack.getAuthor().equals(test.getLast().getAuthor())
                        || !expectedFirst.getTitle().equals(test.getFirst().getTitle())
                        || !expectedBack.getTitle().equals(test.getLast().getTitle())) {
                    return false;
                }
            } catch (Exception e) {
            }

        }
        return true;
    }

    /**
     * This is a tester of sort() in the linkedBookshelf class. We created a few new book objects,
     * and then append them to the bookshelf we created. Creating a new String to contain the expected
     * output. If the expected String has the same data as we expected. Then the method will not return
     * false. If all blocks pass then the whole testSortBooks tester will return true;
     *
     * @return false if the sort method doesn't return the value we expected. Return true if all tester
     * blocks doesn't return false;
     */
    public static boolean testSortBooks() {
        {   // Test: Attribute Title
            Book.resetGenerator();
            LinkedBookshelf test = new LinkedBookshelf();
            Book index0 = new Book("Good Omens", 288, "Gaiman", "Neil");
            Book index1 = new Book("Feed", 608, "Grant", "Mira");
            Book index2 = new Book("Snow Crash", 468, "Stephenson", "Neal");
            Book index3 = new Book("2001", 296, "Clarke C", "Arthur");
            test.appendBook(index0);
            test.appendBook(index1);
            test.appendBook(index2);
            test.appendBook(index3);
            LinkedBookshelf.sort(test, Attribute.TITLE);
            String expectedResult = "TITLE" + "\n" +
                    "3: \"2001\", Clarke C, Arthur (296)\n" +
                    "1: \"Feed\", Grant, Mira (608)\n" +
                    "0: \"Good Omens\", Gaiman, Neil (288)\n" +
                    "2: \"Snow Crash\", Stephenson, Neal (468)" + "\n";
            if (!expectedResult.equals(test.toString())) {
                return false;
            }

        }
        {   // Test: Attribute ID
            Book.resetGenerator();
            LinkedBookshelf test = new LinkedBookshelf();
            Book index0 = new Book("Good Omens", 288, "Gaiman", "Neil");
            Book index1 = new Book("Feed", 608, "Grant", "Mira");
            Book index2 = new Book("Snow Crash", 468, "Stephenson", "Neal");
            Book index3 = new Book("2001", 296, "Clarke C", "Arthur");
            test.appendBook(index0);
            test.appendBook(index1);
            test.appendBook(index2);
            test.appendBook(index3);
            LinkedBookshelf.sort(test, Attribute.ID);
            String expectedResult = "ID\n" +
                    "0: \"Good Omens\", Gaiman, Neil (288)\n" +
                    "1: \"Feed\", Grant, Mira (608)\n" +
                    "2: \"Snow Crash\", Stephenson, Neal (468)\n" +
                    "3: \"2001\", Clarke C, Arthur (296)" + "\n";
            if (!expectedResult.equals(test.toString())) {
                return false;
            }
        }
        {   // Test: Attribute Author
            Book.resetGenerator();
            LinkedBookshelf test = new LinkedBookshelf();
            Book index0 = new Book("Good Omens", 288, "Gaiman", "Neil");
            Book index1 = new Book("Feed", 608, "Grant", "Mira");
            Book index2 = new Book("Snow Crash", 468, "Stephenson", "Neal");
            Book index3 = new Book("2001", 296, "Clarke C", "Arthur");
            test.appendBook(index0);
            test.appendBook(index1);
            test.appendBook(index2);
            test.appendBook(index3);
            LinkedBookshelf.sort(test, Attribute.AUTHOR);
            String expectedResult = "AUTHOR\n" +
                    "3: \"2001\", Clarke C, Arthur (296)\n" +
                    "0: \"Good Omens\", Gaiman, Neil (288)\n" +
                    "1: \"Feed\", Grant, Mira (608)\n" +
                    "2: \"Snow Crash\", Stephenson, Neal (468)" + "\n";
            if (!expectedResult.equals(test.toString())) {
                return false;
            }
        }
        {   // Test: Attribute Page count
            Book.resetGenerator();
            LinkedBookshelf test = new LinkedBookshelf();
            Book index0 = new Book("Good Omens", 288, "Gaiman", "Neil");
            Book index1 = new Book("Feed", 608, "Grant", "Mira");
            Book index2 = new Book("Snow Crash", 468, "Stephenson", "Neal");
            Book index3 = new Book("2001", 296, "Clarke C", "Arthur");
            test.appendBook(index0);
            test.appendBook(index1);
            test.appendBook(index2);
            test.appendBook(index3);
            LinkedBookshelf.sort(test, Attribute.PAGECOUNT);
            String expectedResult = "PAGECOUNT\n" +
                    "0: \"Good Omens\", Gaiman, Neil (288)\n" +
                    "3: \"2001\", Clarke C, Arthur (296)\n" +
                    "2: \"Snow Crash\", Stephenson, Neal (468)\n" +
                    "1: \"Feed\", Grant, Mira (608)" + "\n";
            if (!expectedResult.equals(test.toString())) {
                return false;
            }

        }
        return true;
    }

    /**
     * This is a final check tester of these three testers above. If any of them return false, this
     * test method will return false; Otherwise.
     *
     * @return true if all test methods return true, vice versa, it will return false to the console
     */
    public static boolean runAllTests() {
        if (testAddBooks() != true || testSortBooks() != true || testClear() != true
                || testLinkedNode() != true) {
            return false;
        }
        return true;
    }

    /**
     * This main method will print out the output of this runALlTests method to the console. The
     * output will only be true or false.
     *
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(runAllTests());
    }

}

