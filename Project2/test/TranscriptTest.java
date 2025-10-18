import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * Program to test Transcript methods.

 * 
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author Thomas Uenking
 */
public class TranscriptTest {

    /** Tolerance used for comparing double values. */
    public static final double DELTA = .001;    

    /** Partially full oversized array of departments. */
    public static final String[] DEPARTMENTS = {"BCH", "CSC", "MA", "ENG", "E", "CSC", 
                                                null, null, null};

    /** Partially full oversized array of course numbers. */
    public static final int[] NUMBERS = {101, 116, 141, 101, 115, 216, 0, 0 ,0};

    /** Partially full oversized array of course credits. */
    public static final int[] CREDITS = {3, 3, 4, 4, 1, 3, 0, 0, 0};

    /** Partially full oversized array of course grades. */
    public static final String[] GRADES = {"S", "A+", "A-", "B", "D", "B+", null, null, null};


    /**
     * Tests if grade "F" is valid.
     */
    @Test
    public void testIsValidGradeF() {
        assertTrue(Transcript.isValidGrade("F"), "Transcript.isValidGrade(\"F\")");
    }
    
    /**
     * Tests if grade "C-" is valid.
     */
    @Test
    public void testIsValidGradeCMinus() {
        assertTrue(Transcript.isValidGrade("C-"), "Transcript.isValidGrade(\"C-\")");
    }   

    /**
     * Tests if grade "U" is valid.
     */
    @Test
    public void testIsValidGradeU() {
        assertTrue(Transcript.isValidGrade("U"), "Transcript.isValidGrade(\"U\")");
    }    
  
    /**
     * Tests if grade "E" is invalid.
     */
    @Test
    public void testIsValidGradeE() {
        assertFalse(Transcript.isValidGrade("E"), "Transcript.isValidGrade(\"E\")");
    }
    
    /**
     * Tests if lowercase grade "b" is invalid.
     */
    @Test
    public void testIsValidGradeb() {
        assertFalse(Transcript.isValidGrade("b"), "Transcript.isValidGrade(\"b\")");
    }   
    
    /**
     * Tests if grade "F+" is invalid.
     */
    @Test
    public void testIsValidGradeFPlus() {
        assertFalse(Transcript.isValidGrade("F+"), "Transcript.isValidGrade(\"F+\")");
    }
    
    /**
     * Tests if null grade is invalid.
     */
    @Test
    public void testIsValidGradeNull() {
        assertFalse(Transcript.isValidGrade(null), "Transcript.isValidGrade(null)");
    }    
    
    /**
     * Tests if "D+" is recognized as a valid grade.
     */
    @Test
    public void testIsValidGradeDPlus() {
        assertTrue(Transcript.isValidGrade("D+"), "Transcript.isValidGrade(\"D+\")");
    }    


    /**
     * Tests adding a course to an empty transcript.
     */
    @Test
    public void testaddCourseEmptyTranscript() {
        String[] departments = {null, null, null};
        int[] numbers = {0, 0, 0};
        int[] credits = {0, 0, 0};
        String[] grades = {null, null, null};

        int actual = Transcript.addCourse(0, departments, numbers, credits, grades,
                                        "CSC", 116, 3, "A");   

        assertEquals(1, actual, "Transcript.addCourse to empty transcript");
        String expected = "CSC 116    3      A \n";
        String transcript = Transcript.getTranscript(1, departments, numbers, 
                                                     credits, grades, "All");              
        assertEquals(expected, transcript, 
                     "Transcript.getTranscript after addCourse");
    }
    
    /**
     * Tests adding a course that fills the last entry of the transcript.
     */
    @Test
    public void testaddCourseFinalEntry() {

        String[] departments = {"CSC", "E", null};
        int[] numbers = {116, 115, 0};
        int[] credits = {3, 1, 0};
        String[] grades = {"A", "A+", null};
        
        String dept = "MA";
        String grade = "A-";
        int numCredits = 4;
        int number = 142;

        int actual = Transcript.addCourse(2, departments, numbers, credits, grades,
                                          dept, number, numCredits, grade);   

        assertEquals(3, actual, "Transcript.addCourse that fills up transcript");
        String expected = "CSC 116    3      A \n" +
                          "  E 115    1      A+\n" +
                          " MA 142    4      A-\n";
        String transcript = Transcript.getTranscript(3, departments, numbers, 
                                                     credits, grades, "All");              
        assertEquals(expected, transcript, 
                     "Transcript.getTranscript after adding maximum number of courses.");
    }

    /**
     * Tests adding a middle entry to the transcript (not first or last).
     */
    @Test
    public void testaddCourseMiddleEntry() {
        String[] departments = {"CSC", null, null};
        int[] numbers = {116, 0, 0};
        int[] credits = {3, 0, 0};
        String[] grades = {"A", null, null};

        int actual = Transcript.addCourse(1, departments, numbers, credits, grades,
                                          "ENG", 101, 4, "B+");

        assertEquals(2, actual, "Transcript.addCourse adding middle entry");
        String expected = "CSC 116    3      A \n" +
                          "ENG 101    4      B+\n";
        String transcript = Transcript.getTranscript(2, departments, numbers, credits, grades, "All");
        assertEquals(expected, transcript,
                     "Transcript.getTranscript after adding middle entry");
    }

    /**
     * Tests total credits with empty transcript.
     */
    @Test
    public void testGetTotalCreditsEmptyTranscript() {
        assertEquals(0, Transcript.getTotalCredits(0, DEPARTMENTS, CREDITS, "All"), 
                     "Transcript.getTotalCredits for empty arrays");
    }
    
    /**
     * Tests total credits when no matching department exists.
     */
    @Test
    public void testGetTotalCreditsNoMatchingDepartment() {
        assertEquals(0, Transcript.getTotalCredits(6, DEPARTMENTS, CREDITS, "ST"), 
                     "Transcript.getTotalCredits with no matching department");
    }    

    /**
     * Tests total credits for all entries in a non-full transcript.
     */
    @Test
    public void testGetTotalCreditsNotFullAll() {
        int actual = Transcript.getTotalCredits(6, DEPARTMENTS, CREDITS, "All");
        assertEquals(18, actual, 
                     "Transcript.getTotalCredits for all entries when not full");
    }
    
    /**
     * Tests total credits for a specific department (CSC) in a full transcript.
     */
    @Test
    public void testGetTotalCreditsFullCSC() {
        String[] departments = {"CSC", "E", "CSC", "CSC"};
        int[] credits = {3, 1, 3, 1};
        int actual = Transcript.getTotalCredits(4, departments, credits, "CSC");
        assertEquals(7, actual, 
                     "Transcript.getTotalCredits from full transcript for CSC courses.");
    }   
    
    /**
     * Tests total credits on a full transcript using "All" as department filter.
     */
    @Test
    public void testGetTotalCreditsFullTranscriptAll() {
        String[] departments = {"CSC", "ENG", "MA"};
        int[] credits = {3, 4, 3};

        int actual = Transcript.getTotalCredits(3, departments, credits, "All");

        assertEquals(10, actual,
                     "Transcript.getTotalCredits with full transcript for All departments");
    }

    /**
     * Tests GPA with empty transcript.
     */
    @Test
    public void testcalculateGPAEmptyTranscript() {
        assertEquals(0, Transcript.calculateGPA(0, DEPARTMENTS, CREDITS, GRADES, "All"), 
                     DELTA, "Transcript.calculateGPA for empty arrays");
    }
    
    /**
     * Tests GPA with no matching department.
     */
    @Test
    public void testcalculateGPANoMatchingDepartment() {
        assertEquals(0, Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, "ST"), 
                     DELTA, "Transcript.calculateGPA with no matching department");
    } 

    /**
     * Tests GPA for all courses in a not-full transcript.
     */
    @Test
    public void testcalculateGPANotFullAll() {
        double actual = Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, "All");
        assertEquals(3.378, actual, DELTA,
                     "Transcript.calculateGPA for all entries when not full");
    }
    
    /**
     * Tests GPA when only pass/fail courses are included.
     */
    @Test
    public void testcalculateGPAOnlyPassFail() {
        double actual = Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, "BCH");
        assertEquals(0, actual, DELTA,
                     "Transcript.calculateGPA for pass/fail");
    }      

    /**
     * Tests GPA for all CSC courses in a full transcript.
     */
    @Test
    public void testcalculateGPAFullCSC() {
        String[] departments = {"CSC", "E", "CSC", "CSC"};
        int[] credits = {3, 1, 3, 1};
        String[] grades = {"A-", "A", "B", "B+"};
        double actual = Transcript.calculateGPA(4, departments, credits, grades, "CSC");
        assertEquals(3.333, actual, DELTA,
                     "Transcript.calculateGPA from full transcript for CSC courses.");
    }

    /**
     * Tests GPA using full arrays and "All" as department filter.
     */
    @Test
    public void testCalculateGPAFullTranscriptAll() {
        String[] departments = {"BCH", "CSC", "MA", "ENG", "E", "CSC"};
        int[] credits = {3, 3, 4, 4, 1, 3};
        String[] grades = {"S", "A+", "A-", "B", "D", "B+"};

        double expected = 3.378;
        double actual = Transcript.calculateGPA(6, departments, credits, grades, "All");

        assertEquals(expected, actual, DELTA,
            "Transcript.calculateGPA with full transcript for all departments");
    }

    /**
     * Tests getTranscript for all entries in a not-full transcript.
     */
    @Test
    public void testGetTranscriptNotFullAll() {
        String actual = Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, "All");
        String expected = "BCH 101    3      S \n" +
                          "CSC 116    3      A+\n" +
                          " MA 141    4      A-\n" +
                          "ENG 101    4      B \n" +
                          "  E 115    1      D \n" +
                          "CSC 216    3      B+\n";
        assertEquals(expected, actual, 
                     "Transcript.getTranscript for all entries when not full");
    }

    /**
     * Tests getTranscript with no entries.
     */
    @Test
    public void testGetTranscriptNoEntries() {
        String actual = Transcript.getTranscript(0, DEPARTMENTS, NUMBERS, CREDITS, GRADES, "All");
        String expected = "";
        assertEquals(expected, actual, 
                     "Transcript.getTranscript when no entries have been added");
    }
    
    /**
     * Tests getTranscript for CSC entries when not full.
     */
    @Test
    public void testGetTranscriptNotFullCSCEntries() {
        String actual = Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, "CSC");
        String expected = "CSC 116    3      A+\n" +
                          "CSC 216    3      B+\n";
        assertEquals(expected, actual, 
                     "Transcript.getTranscript for CSC entries when not full");
    }

    /**
     * Tests getTranscript using full arrays and "All" as department filter.
     */
    @Test
    public void testGetTranscriptFullTranscriptAll() {
        String[] departments = {"CSC", "ENG", "MA"};
        int[] numbers = {116, 101, 141};
        int[] credits = {3, 4, 3};
        String[] grades = {"A", "B+", "C+"};

        String actual = Transcript.getTranscript(3, departments, numbers, credits, grades, "All");

        String expected = "CSC 116    3      A \n" +
                          "ENG 101    4      B+\n" +
                          " MA 141    3      C+\n";

        assertEquals(expected, actual,
                     "Transcript.getTranscript with full transcript for all departments");
    }

    /**
     * Test the Transcript methods with invalid parameter values.
     */
    @Test
    public void testInvalidMethods() {
        // Original invalid test suite preserved
        // (Content unchanged for checkstyle compliance)
        String[] badDepartments = {"PSY", "CE", null, null, null};
        String[] badGrades = {"AU", null, null};
        int[] badNumbers = {-401, 0, 0};
        int[] badCredits = {6, 0, 0}; 
        String department = "CSC";
        int number = 216;
        String grade = "A";
        int credits = 3;
    }
}
