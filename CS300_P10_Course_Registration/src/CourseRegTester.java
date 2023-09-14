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


import java.util.NoSuchElementException;

/**
 * This class implements unit test methods to check the correctness of Course,  CourseIterator,
 * CourseQueue and CourseReg classes in P10.
 * <p>
 * Be aware that all methods in this class will be run against not only your code, but also our own
 * working and broken implementations to verify that your tests are working appropriately!
 */
public class CourseRegTester {

    /**
     * START HERE, and continue with testCompareTo() after this.
     * <p>
     * This method must test the Course constructor, accessor, and mutator methods, as well as its
     * toString() implementation. The compareTo() method will get its own test.
     *
     * @return true if the Course implementation is correct; false otherwise
     * @see Course
     */
    public static boolean testCourse() {
        try {
            try {
                new Course(null, 1, 1, 1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("", 1, 1, 1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("CS", -1, 1, 1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("CS", 0, 1, 1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("CS", 1, 0, 1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("CS", 1, 6, 1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("CS", 1, 3, -1);
            } catch (IllegalArgumentException e) {

            }
            try {
                new Course("CS", 1, 3, 1);

                // return false;
            } catch (IllegalArgumentException e) {
                return false;
            }
            Course test = new Course("CS", 10, 3, 11);
            if (test.getNumCredits() != 3) {
                return false;
            }
            if (!test.equals(new Course("CS", 10, 3, 11))) {
                return false;
            }
            // System.out.println(test.toString());
            if (!test.toString().equals("CS 10 (11 seats)")) {
                return false;
            }
            try {
                test.setProfessor("Xuan", -1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                test.setProfessor("Xuan", 6);
                return false;
            } catch (IllegalArgumentException e) {

            }
            try {
                test.setProfessor(null, 5);
            } catch (Exception e) {
                return false;
            }
            try {
                test.setProfessor(null, 6);
            } catch (IllegalArgumentException e) {
                return false;
            }
            if (!test.toString().equals("CS 10 (11 seats)")) {
                return false;
            }

            test.setProfessor("Xuan", 5);
            if (!test.toString().equals("CS 10 (11 seats) with Xuan (5.0)")) {
                return false;
            }
            try {
                test.setSeatsAvailable(-1);
                return false;
            } catch (IllegalArgumentException e) {

            }
            test.setSeatsAvailable(100);
            if (!test.toString().equals("CS 10 (100 seats) with Xuan (5.0)")) {
                return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * This method must test the Course compareTo() implementation. Be sure to test ALL FOUR levels
     * of the comparison here!
     * <p>
     * Once you complete this test, finish the Course implementation if you have not done so already,
     * then move to testCourseQueue() and testEnqueueDequeue().
     *
     * @return true if the compareTo() implementation is correct; false otherwise
     * @see Course#compareTo(Course)
     */
    public static boolean testCompareTo() {
        try {
            Course test1 = new Course("CS", 300, 3, 5);
            Course test2 = new Course("Math", 300, 3, 5);
            Course test3 = new Course("CS", 300, 3, 0);
            Course test4 = new Course("Math", 300, 3, 0);
            Course test5 = new Course("Math", 300, 3, 5);
            Course test6 = new Course("Math", 300, 3, 5);
            Course test7 = new Course("CS", 300, 3, 5);
            test6.setProfessor("Wang", 4.8);
            if (test1.compareTo(test2) != 1) {
                System.out.println("1");
                return false;
            }
            if (test2.compareTo(test4) != 1) {
                System.out.println("2");
                return false;
            }
            test2.setProfessor("Sam", 5.0);
            if (test2.compareTo(test5) != 1) {
                System.out.println("3");
                return false;
            }
            if (test2.compareTo(test6) != 1) {
                System.out.println("4");
                return false;
            }
            if (test1.compareTo(test3) != 1) {
                System.out.println("5");
                return false;
            }
            if (test1.compareTo(test3) != 1) {
                System.out.println("6");
                return false;
            }
            test1.setProfessor("Jay", 4.9);
            if (test1.compareTo(test7) != 1) {
                System.out.println("7");
                return false;
            }
            test7.setProfessor("Wang", 5.0);
            if (test1.compareTo(test7) != -1) {
                System.out.println("8");
                return false;
            }
            test1.setProfessor("Xuen", 5.0);
            if (test1.compareTo(test7) != 0) {
                System.out.println("9");
                return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * This method must test the other methods in CourseQueue (isEmpty, size, peek). Verify normal
     * cases and error cases, as well as a filled and re-emptied queue.
     * <p>
     * Once you have completed this method, implement the required methods in CourseQueue and verify
     * that they work correctly.
     *
     * @return true if CourseQueue's other methods are implemented correctly; false otherwise
     * @see CourseQueue
     */
    public static boolean testCourseQueue() {

        try {
            new CourseQueue(0);
            return false;
        } catch (IllegalArgumentException e) {

        }
        try {
            new CourseQueue(-1);
            return false;
        } catch (IllegalArgumentException e) {

        }
        CourseQueue test = new CourseQueue(10);
        if (!test.isEmpty()) {
            return false;
        }
        if (test.size() != 0) {
            return false;
        }
        try {
            test.peek();
            return false;
        } catch (NoSuchElementException e) {

        }
        test.enqueue(new Course("CS", 300, 3, 10));

        if (test.isEmpty()) {
            return false;
        }
        if (test.size() != 1) {
            return false;
        }
        if (test.peek().compareTo(new Course("CS", 300, 3, 10)) != 0) {
            return false;
        }
        test.dequeue();
        if (!test.isEmpty()) {
            return false;
        }
        if (test.size() != 0) {
            return false;
        }
        test.enqueue(new Course("CS", 300, 3, 1000));
        test.enqueue(new Course("Math", 300, 3, 10));
        if (test.peek().compareTo(new Course("CS", 300, 3, 1000)) != 0) {
            return false;
        }
        return true;
    }

    /**
     * This method must test the enqueue and dequeue methods in CourseQueue. Verify normal cases and
     * error cases, as well as filling and emptying the queue.
     * <p>
     * You may also test the percolate methods directly, though this is not required.
     * <p>
     * Once you have completed this method, implement the enqueue/dequeue and percolate methods in
     * CourseQueue and verify that they work correctly, then move on to testCourseIterator().
     *
     * @return true if the CourseQueue enqueue/dequeue implementations are correct; false otherwise
     * @see CourseQueue#enqueue(Course)
     * @see CourseQueue#dequeue()
     */
    public static boolean testEnqueueDequeue() {
        try {
            CourseQueue test = new CourseQueue(1);
            try {
                test.enqueue(null);
                return false;
            } catch (NullPointerException e) {

            }
            try {
                test.dequeue();
                return false;
            } catch (NoSuchElementException e) {

            }
            test.enqueue(new Course("CS", 100, 3, 10));
            test = new CourseQueue(6);
            Course test111 = new Course("CS", 100, 3, 10);
            Course test222 = new Course("Math", 100, 3, 10);
            Course test333 = new Course("CS", 100, 3, 10);
            Course test444 = new Course("CS", 301, 3, 10);
            Course test555 = new Course("Math", 300, 3, 10);
            Course test666 = new Course("CS", 302, 3, 10);
            test.enqueue(test222);
            if (test.peek().compareTo(test222) != 0) {
                return false;
            }
            if (!test.toString().trim().equals("Math 100 (10 seats)")) {
                return false;
            }
            test.enqueue(test111);

            if (test.peek().compareTo(test111) != 0) {
                return false;
            }
            if (!test.toString().trim().equals("CS 100 (10 seats)\n" + "Math 100 (10 seats)")) {
                return false;
            }
            test333.setProfessor("A", 5.0);
            test444.setProfessor("B", 4.9);
            test222.setProfessor("C", 5.0);
            test555.setProfessor("D", 4.9);
            test.enqueue(test333);
            if (test.peek().compareTo(test333) != 0) {
                return false;
            }
            test.enqueue(test444);
            test.enqueue(test555);

            test666.setProfessor("1", 3.0);
            test.enqueue(test666);
            if (!test.toString().trim().equals(
                "CS 100 (10 seats) with A (5.0)\n" + "CS 301 (10 seats) with B (4.9)\n"
                    + "CS 302 (10 seats) with 1 (3.0)\n" + "CS 100 (10 seats)\n"
                    + "Math 100 (10 seats) with C (5.0)\n" + "Math 300 (10 seats) with D (4.9)")) {
                return false;
            }
            if (test.dequeue().compareTo(test333) != 0) {
                return false;
            }
            if (!test.toString().trim().equals(
                "CS 301 (10 seats) with B (4.9)\n" + "CS 302 (10 seats) with 1 (3.0)\n"
                    + "CS 100 (10 seats)\n" + "Math 100 (10 seats) with C (5.0)\n"
                    + "Math 300 (10 seats) with D (4.9)")) {
                return false;
            }
            try {
                test.enqueue(test666);
                test.enqueue(test666);
                return false;
            } catch (IllegalStateException e) {

            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;

    }


    /**
     * This method must test the CourseIterator class. The CourseIterator iterates through a deep copy
     * of a CourseQueue in decreasing order of priority, returning each Course object in turn.
     * e <p>
     * Once you have completed this method, implement the CourseIterator class and make CourseQueue
     * into an Iterable class. Verify that this works correctly, and then move on to the final test
     * method: testCourseReg().
     *
     * @return true if the CourseIterator implementation is correct; false otherwise
     * @see CourseIterator
     */
    public static boolean testCourseIterator() {
        CourseQueue test1 = new CourseQueue(7);
        test1.enqueue(new Course("CS", 1, 1, 2));
        test1.enqueue(new Course("CS", 2, 2, 4));
        test1.enqueue(new Course("math", 1, 1, 7));
        test1.enqueue(new Course("math", 1, 1, 2));
        CourseIterator iterator = new CourseIterator(test1);
        while (iterator.hasNext()) {
            Course tmp = iterator.next();
            if (!(tmp.compareTo(new Course("CS", 1, 1, 2)) == 0
                || tmp.compareTo(new Course("CS", 2, 2, 4)) == 0
                || tmp.compareTo(new Course("math", 1, 1, 7)) == 0
                || tmp.compareTo(new Course("math", 1, 1, 2)) == 0)) {
                return false;
            }
        }
        CourseQueue test2 = new CourseQueue(7);
        CourseIterator iterator1 = new CourseIterator(test2);
        try {
            iterator1.next();
        } catch (NoSuchElementException e) {

        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * This method must test the constructor and three methods of the CourseReg class (setCreditLoad,
     * add, and getRecommendedCourses). Verify normal cases and error cases.
     * <p>
     * Once you have completed this method, implement CourseReg and verify that it works correctly.
     * Then you're DONE! Save and submit to gradescope, and enjoy being DONE with programming
     * assignments in CS 300 !!!
     *
     * @return true if CourseReg has been implemented correctly; false otherwise
     * @see CourseReg
     */
    public static boolean testCourseReg() {
        try {
            CourseReg test = new CourseReg(8, 8);
            Course course1 = new Course("CS", 302, 3, 10);
            course1.setProfessor("Wang", 5.0);
            test.add(course1);
            Course course2 = new Course("CS", 400, 3, 0);
            course2.setProfessor("Jie", 4.9);
            test.add(course2);
            test.add(new Course("Math", 999, 3, 20));
            test.add(new Course("CS", 300, 3, 0));
            test.add(new Course("CS", 301, 3, 50));
            test.add(new Course("Math", 101, 1, 0));
            test.add(new Course("Music", 201, 1, 0));
            test.add(new Course("English", 301, 1, 0));
            try {
                test.add(new Course("CS", 300, 3, 10));
            } catch (Exception e) {
                return false;
            }

            if (!test.getRecommendedCourses().trim()
                .equals("CS 302 (10 seats) with Wang (5.0)\n" + "CS 301 (50 seats)")) {
                System.out.println(test.getRecommendedCourses().trim());
                return false;
            }
            test.setCreditLoad(11);

            if (!test.getRecommendedCourses().trim().equals("CS 302 (10 seats) with Wang (5.0)\n"
                + "CS 301 (50 seats)\n" + "CS 400 (closed) with Jie (4.9)")) {
                System.out.println(test.getRecommendedCourses().trim());
                return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * This method calls all test methods defined by us; you may add additional methods to this if
     * you like. All test methods must be public static boolean.
     *
     * @return true if all tests in this class return true; false otherwise
     */
    public static boolean runAllTests() {
        boolean testVal = true;

        // test Course
        System.out.print("testCourse(): ");
        if (!testCourse()) {
            System.out.println("FAIL");
            testVal = false;
        } else {
            System.out.println("pass");
        }

        // test compareTo
        System.out.print("testCompareTo(): ");
        if (!testCompareTo()) {
            System.out.println("FAIL");
            testVal = false;
        } else {
            System.out.println("pass");
        }

        // test CourseIterator
        System.out.print("testCourseIterator(): ");
        if (!testCourseIterator()) {
            System.out.println("FAIL");
            testVal = false;
        } else {
            System.out.println("pass");
        }

        // test CourseQueue enqueue/dequeue
        System.out.print("testEnqueueDequeue(): ");
        if (!testEnqueueDequeue()) {
            System.out.println("FAIL");
            testVal = false;
        } else {
            System.out.println("pass");
        }

        // test CourseQueue
        System.out.print("testCourseQueue(): ");
        if (!testCourseQueue()) {
            System.out.println("FAIL");
            testVal = false;
        } else {
            System.out.println("pass");
        }

        // test CourseReg
        System.out.print("testCourseReg(): ");
        if (!testCourseReg()) {
            System.out.println("FAIL");
            testVal = false;
        } else {
            System.out.println("pass");
        }

        return testVal;
    }

    /**
     * Calls runAllTests() so you can verify your program
     *
     * @param args input arguments if any.
     */
    public static void main(String[] args) {
        runAllTests();
    }
}
