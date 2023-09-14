//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    P07 Quizzer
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
//// Partner Lecturer's Name: Mouna
////
//// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
////   __x_ Write-up states that pair programming is allowed for this assignment.
////   __x_ We have both read and understand the course Pair Programming Policy.
////   __x_ We have registered our team prior to the team registration deadline.
////
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////


/**
 * An enum representing the three states of the quiz list: - ALL (all questions) - CORRECT (only
 * correctly answered questions) - INCORRECT (only incorrectly answered questions)
 */
public enum ListingMode {
    /**
     * ALL stands for listing ALL the MultipleChoiceQuestions in the quiz6
     */
    ALL,
    /**
     * CORRECT stands for listing the correct MultipleChoiceQuestions only (answered correctly)
     */
    CORRECT,
    /**
     * INCORRECT stands for listing the incorrect MultipleChoiceQuestions only (answered
     * incorrectly)
     */
    INCORRECT;
}
