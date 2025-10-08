import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * Program to test Transcript methods
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author 
 */
public class TranscriptTest {

    // TODO: Javadoc all methods and class constants to pass checkstyle tool. 
    // Reminder that magic numbers are allowed in test program
    
    
    /** tolerance used for comparing double values */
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


    @Test
    public void testIsValidGradeF() {
        assertTrue(Transcript.isValidGrade("F"), "Transcript.isValidGrade(\"F\")");
    }
    
    @Test
    public void testIsValidGradeCMinus() {
        assertTrue(Transcript.isValidGrade("C-"), "Transcript.isValidGrade(\"C-\")");
    }   

      
    @Test
    public void testIsValidGradeU() {
        assertTrue(Transcript.isValidGrade("U"), "Transcript.isValidGrade(\"U\")");
    }    
  

    @Test
    public void testIsValidGradeE() {
        assertFalse(Transcript.isValidGrade("E"), "Transcript.isValidGrade(\"E\")");
    }
    
 
    @Test
    public void testIsValidGradeb() {
        assertFalse(Transcript.isValidGrade("b"), "Transcript.isValidGrade(\"b\")");
    }   
    

    @Test
    public void testIsValidGradeFPlus() {
        assertFalse(Transcript.isValidGrade("F+"), "Transcript.isValidGrade(\"F+\")");
    }
    

    @Test
    public void testIsValidGradeNull() {
        assertFalse(Transcript.isValidGrade(null), "Transcript.isValidGrade(null)");
    }    
        
    
    // TODO:
    // Add 1 more test case here for the isValidGrade method. 
    //    1. create a testIsValidGradeDPlus() method to test
    //       if "D+" is a valid grade.
    // Test should be in its own method with an @Test   
    
    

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

    // TODO:
    // Add 1 more test case here for the addCourse method. 
    //    1. create a testaddCourseMiddleEntry() method to test adding an  
    //       entry that is neither the first nor last entry in the transcript.
    //       (e.g. if transcript can hold 3 entries, start with one course
    //        already added and test adding a secound course).
    // Test should be in its own method with an @Test 
    

    @Test
    public void testGetTotalCreditsEmptyTranscript() {
               
        assertEquals(0, Transcript.getTotalCredits(0, DEPARTMENTS, CREDITS, "All"), 
                     "Transcript.getTotalCredits for empty arrays");
    
    }
    
    @Test
    public void testGetTotalCreditsNoMatchingDepartment() {
               
        assertEquals(0, Transcript.getTotalCredits(6, DEPARTMENTS, CREDITS, "ST"), 
                     "Transcript.getTotalCredits with no matching department");
    
    }    


    @Test
    public void testGetTotalCreditsNotFullAll() {
        
        int actual = Transcript.getTotalCredits(6, DEPARTMENTS, CREDITS, "All");
        
        assertEquals(18, actual, 
                     "Transcript.getTotalCredits for all entries when not full");
    
    }
    

    @Test
    public void testGetTotalCreditsFullCSC() {
        
        String[] departments = {"CSC", "E", "CSC", "CSC"};
        int[] credits = {3, 1, 3, 1};
           
        
        int actual = Transcript.getTotalCredits(4, departments, credits, "CSC");
        
        assertEquals(7, actual, 
                     "Transcript.getTotalCredits from full transcript for CSC couses.");
    
    }   
    
    

    // TODO:
    // Add 1 more test case here for the getTotalCredits method. 
    //    1. create an testGetTotalCreditsFullTranscriptAll() that uses full arrays 
    //       as input.
    // Test should be in its own method with an @Test   


    @Test
    public void testcalculateGPAEmptyTranscript() {
               
        assertEquals(0, Transcript.calculateGPA(0, DEPARTMENTS, CREDITS, GRADES, "All"), 
                     DELTA, "Transcript.calculateGPA for empty arrays");
    
    }
    
    @Test
    public void testcalculateGPANoMatchingDepartment() {
               
        assertEquals(0, Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, "ST"), 
                     DELTA, "Transcript.calculateGPA with no matching department");
    
    } 

 
    @Test
    public void testcalculateGPANotFullAll() {
        
        double actual = Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, "All");
        
        assertEquals(3.378, actual, DELTA,
                     "Transcript.calculateGPA for all entries when not full");
    
    }
    
   
   
    @Test
    public void testcalculateGPAOnlyPassFail() {
        
        double actual = Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, "BCH");
        
        assertEquals(0, actual, DELTA,
                     "Transcript.calculateGPA for pass/fail");
    
    }      
    

    @Test
    public void testcalculateGPAFullCSC() {
        
        String[] departments = {"CSC", "E", "CSC", "CSC"};
        int[] credits = {3, 1, 3, 1};
        String[] grades = {"A-", "A", "B", "B+"};
           
        
        double actual = Transcript.calculateGPA(4, departments, credits, grades, "CSC");
        
        assertEquals(3.333, actual, DELTA,
                     "Transcript.calculateGPA from full transcript for CSC couses.");
    
    }   
    
    

    // TODO:
    // Add 1 more test case here for the calculateGPA method. 
    //    1. create an testcalculateGPAFullTranscriptAll() that uses full arrays 
    //       as input.
    // Test should be in its own method with an @Test   
    


    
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

    @Test
    public void testGetTranscriptNoEntries() {

        String actual = Transcript.getTranscript(0, DEPARTMENTS, NUMBERS, CREDITS, GRADES, "All");
        String expected = "";

        assertEquals(expected, actual, 
                     "Transcript.getTranscript when no entries have been added");
    }
    
    @Test
    public void testGetTranscriptNotFullCSCEntries() {

        String actual = Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, "CSC");

        
        String expected = "CSC 116    3      A+\n" +
                          "CSC 216    3      B+\n";
                                      
        assertEquals(expected, actual, 
                     "Transcript.getTranscript for CSC entries when not full");
    }
    

    // TODO:
    // Add 1 more test case here for the getTranscript method. 
    //    1. create an testGetTranscriptFullTranscriptAll() that uses full arrays 
    //       as input.
    // Test should be in its own method with an @Test   

 


    /**
     * Test the Transcript methods with invalid parameter values
     */
    @Test
    public void testInvalidMethods() {

        // Invalid test cases are provided for you below - You do NOT
        // need to add additional invalid tests. Just make sure these
        // pass!


        String[] badDepartments = {"PSY", "CE", null, null, null};
        String[] badGrades = {"AU", null, null};
        int[] badNumbers = {-401, 0, 0};
        int[] badCredits = {6, 0, 0}; 
 
        String department = "CSC";
        int number = 216;
        String grade = "A";
        int credits = 3;


        /* test negative number of courses */
        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(-5, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department, 
                                       number, credits, grade), 
                  "Transcript.addCourse(-5, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department," + 
                                       "number, credits, grade)");
        assertEquals("Negative number of courses", exception.getMessage(),
                  "Testing Transcript.addCourse() - Negative number of courses exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(-2, DEPARTMENTS, CREDITS, department), 
                  "Transcript.getTotalCredits(-2, DEPARTMENTS, CREDITS, department)");
        assertEquals("Negative number of courses", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Negative number of courses exception message");

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(-100, DEPARTMENTS, CREDITS, GRADES, department), 
                  "Transcript.calculateGPA(-100, DEPARTMENTS, CREDITS, GRADES, department)");
        assertEquals("Negative number of courses", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Negative number of courses exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(-1, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department),
               "Transcript.getTranscript(-1, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department)");
        assertEquals("Negative number of courses", exception.getMessage(),
            "Testing Transcript.getTranscript() - Negative number of courses exception message");

        /* test null departments and that it is tested before no room for department */
        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.addCourse(9, null, NUMBERS, CREDITS, GRADES, department,
                                                   number, credits, grade), 
                  "Transcript.addCourse(9, null, NUMBERS, CREDITS, GRADES, department," +
                                        "number, credits, grade)");
        assertEquals("Null departments", exception.getMessage(),
                  "Testing Transcript.addCourse() - Null departments exception message");


        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(9, null, null, department), 
                  "Transcript.getTotalCredits(9, null, null, department)");
        assertEquals("Null departments", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Null departments exception message"); 


        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(10, null, CREDITS, GRADES, department), 
                  "Transcript.calculateGPA(10, null, CREDITS, GRADES, department)");
        assertEquals("Null departments", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Null departments exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(9, null, NUMBERS, CREDITS, GRADES, department),
                  "Transcript.getTranscript(9, null, NUMBERS, CREDITS, GRADES, department)");
        assertEquals("Null departments", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Null departments exception message");


        /* tests null numbers and that it is tested before null department */
        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.addCourse(6, DEPARTMENTS, null, CREDITS, GRADES, null, 
                                                   number, credits, grade), 
                  "Transcript.addCourse(6, DEPARTMENTS, null, CREDITS, GRADES, null," + 
                                        "number, credits, grade)");
        assertEquals("Null numbers", exception.getMessage(),
                  "Testing Transcript.addCourse() - Null numbers exception message");
                  
                  
        /* tests null numbers and that it is tested before too few departments */    
        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.getTranscript(6, badDepartments, null, CREDITS, GRADES,
                                                       department),  
                 "Transcript.getTranscript(6, badDepartments, null, CREDITS, GRADES, department)");
        assertEquals("Null numbers", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Null numbers exception message");


        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.addCourse(6, DEPARTMENTS, NUMBERS, null, GRADES, 
                                                   department, number, credits, grade), 
                  "Transcript.addCourse(6, DEPARTMENTS, NUMBERS, null, GRADES, department," + 
                                        "number, credits, grade)");
        assertEquals("Null credits", exception.getMessage(),
                  "Testing Transcript.addCourse() - Null credits exception message");
                              
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(9, badDepartments, null, department), 
                  "Transcript.getTotalCredits(9, badDepartments, null, department)");
        assertEquals("Null credits", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Null credits exception message");  

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(10, DEPARTMENTS, null, null, department), 
                  "Transcript.calculateGPA(10, DEPARTMENTS, null, null, department)");
        assertEquals("Null credits", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Null credits exception message");
                  
        /* tests null credits and that it is tested before null grades */                   
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, null, null, department),
                  "Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, null, null, department)");
        assertEquals("Null credits", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Null credits exception message");

        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, null, 
                                                   department, number, credits, grade), 
                  "Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, null, department," + 
                                        "number, credits, grade)");
        assertEquals("Null grades", exception.getMessage(),
                  "Testing Transcript.addCourse() - Null grades exception message");
                  
                                    
        /* tests null grades and that it is tested before null entries */   
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(6, DEPARTMENTS, badCredits, null, department), 
                  "Transcript.calculateGPA(6, DEPARTMENTS, badCredits, null, department)");
        assertEquals("Null grades", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Null grades exception message");
                  
                  
        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, null,
                                                       department),  
                  "Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, null, department)");
        assertEquals("Null grades", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Null grades exception message"); 

        /* tests full departments and that it is tested before numbers, grades, or credits */
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(6, badDepartments, badNumbers, badCredits, badGrades, 
                                       department, number, credits, grade), 
                  "Transcript.addCourse(6, badDepartments, badNumbers, badCredits, badGrades, " + 
                                        "department, number, credits, grade)");
        assertEquals("No room for department", exception.getMessage(),
                  "Testing Transcript.addCourse() - No room for department exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(3, DEPARTMENTS, badNumbers, CREDITS, GRADES, 
                                       department, number, credits, grade), 
                  "Transcript.addCourse(3, DEPARTMENTS, badNumbers, CREDITS, GRADES, " + 
                                        "department, number, credits, grade)");
        assertEquals("No room for number", exception.getMessage(),
                  "Testing Transcript.addCourse() - No room for number exception message"); 
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(3, DEPARTMENTS, NUMBERS, badCredits, GRADES, 
                                       department, number, credits, grade), 
                  "Transcript.addCourse(3, DEPARTMENTS, NUMBERS, badCredits, GRADES, " + 
                                        "department, number, credits, grade)");
        assertEquals("No room for credits", exception.getMessage(),
                  "Testing Transcript.addCourse() - No room for credits exception message"); 
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(3, DEPARTMENTS, NUMBERS, CREDITS, badGrades, 
                                       department, number, credits, grade), 
                  "Transcript.addCourse(3, DEPARTMENTS, NUMBERS, CREDITS, badGrades, " + 
                                        "department, number, credits, grade)");
        assertEquals("No room for grade", exception.getMessage(),
                  "Testing Transcript.addCourse() - No room for grade exception message");
 
        /* tests null departments entry and that it is tested before invalid numbers, grades, 
           or credits entries */                         
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(6, badDepartments, badNumbers, badCredits, badGrades, 
                                           department), 
               "Transcript.getTranscript(6, badDepartments, badNumbers, badCredits, badGrades," + 
                                        " department)");
        assertEquals("Too few departments", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Too few department exception message");   

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(6, badDepartments, badCredits, department), 
                  "Transcript.getTotalCredits(6, badDepartments, badCredits, department)");
        assertEquals("Too few departments", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Too few departments exception message");  

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(6, badDepartments, badCredits, badGrades, department), 
                  "Transcript.calculateGPA(6, badDepartments, badCredits, badGrades,, department)");
        assertEquals("Too few departments", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Too few departments exception message"); 


        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(4, DEPARTMENTS, badNumbers, CREDITS, GRADES, 
                                       department), 
                  "Transcript.getTranscript(4, DEPARTMENTS, badNumbers, CREDITS, GRADES, " + 
                                        "department)");
        assertEquals("Too few numbers", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Too few numbers exception message"); 

        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(4, DEPARTMENTS, NUMBERS, badCredits, badGrades, 
                                       department), 
                  "Transcript.getTranscript(4, DEPARTMENTS, NUMBERS, badCredits, badGrades, " + 
                                        "department)");
        assertEquals("Too few credits", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Too few credits exception message");  

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(4, DEPARTMENTS, badCredits, department), 
                  "Transcript.getTotalCredits(4, DEPARTMENTS, badCredits,, department)");
        assertEquals("Too few credits", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Too few credits exception message");  

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(4, DEPARTMENTS, badCredits, badGrades, department), 
                  "Transcript.calculateGPA(4, DEPARTMENTS, badCredits, badGrades,, department)");
        assertEquals("Too few credits", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Too few credits exception message");      


        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(4, DEPARTMENTS, NUMBERS, CREDITS, badGrades, 
                                       department), 
                  "Transcript.getTranscript(4, DEPARTMENTS, NUMBERS, CREDITS, badGrades, " + 
                                        "department)");
        assertEquals("Too few grades", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Too few grades exception message");  
                                   
        exception = assertThrows(IllegalArgumentException.class,
             () -> Transcript.calculateGPA(4, DEPARTMENTS, CREDITS, badGrades, department), 
                  "Transcript.calculateGPA(4, DEPARTMENTS, CREDITS, badGrades,, department)");
        assertEquals("Too few grades", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Too few grades exception message");  
 
        
        /* tests null departments entry and that it is tested before cannot add  (or match)
           null department */
        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.addCourse(7, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null, 
                                                   number, credits, grade), 
                  "Transcript.addCourse(7, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null," +
                                        "number, credits, grade)");
        assertEquals("Null department", exception.getMessage(),
                  "Testing Transcript.addCourse() - Null department exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
                        () -> Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null, 
                                                   number, credits, grade), 
                  "Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null," +
                                        "number, credits, grade)");
        assertEquals("Cannot add null department", exception.getMessage(),
                  "Testing Transcript.addCourse() - Cannot add null department exception message"); 

        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(7, DEPARTMENTS, CREDITS, null), 
                  "Transcript.getTotalCredits(7, DEPARTMENTS, CREDITS, null)");
        assertEquals("Null department", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Null department exception message");  

                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(7, DEPARTMENTS, CREDITS, GRADES, null), 
                  "Transcript.calculateGPA(7, DEPARTMENTS, CREDITS, GRADES, null)");
        assertEquals("Null department", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Null department exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(7, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null),  
                "Transcript.getTranscript(7, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null)");
        assertEquals("Null department", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Null department exception message"); 
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(6, DEPARTMENTS, CREDITS, null), 
                  "Transcript.getTotalCredits(6, DEPARTMENTS, CREDITS, null)");
        assertEquals("Cannot match null department", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - " + 
            "Cannot match null department exception message");


        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, null), 
                  "Transcript.calculateGPA(6, DEPARTMENTS, CREDITS, GRADES, null)");
        assertEquals("Cannot match null department", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Cannot match null department exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null),  
                "Transcript.getTranscript(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, null)");
        assertEquals("Cannot match null department", exception.getMessage(),
            "Testing Transcript.getTranscript() - Cannot match null department exception message");
                  

        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(2, DEPARTMENTS, badNumbers, CREDITS, GRADES, department, 
                                                   number, credits, grade), 
                  "Transcript.addCourse(2, DEPARTMENTS, badNumbers, CREDITS, GRADES, department," +
                                        "number, credits, grade)");
        assertEquals("Invalid number", exception.getMessage(),
                  "Testing Transcript.addCourse() - Invalid number exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department, 
                                                   -1, credits, grade), 
                  "Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department," +
                                        "-1, credits, grade)");
        assertEquals("Cannot add invalid number", exception.getMessage(),
                  "Testing Transcript.addCourse() - Cannot add invalid number exception message");  

        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(2, DEPARTMENTS, badNumbers, CREDITS, GRADES, department),
              "Transcript.getTranscript(2, DEPARTMENTS, badNumbers, CREDITS, GRADES, department)");
        assertEquals("Invalid number", exception.getMessage(),
            "Testing Transcript.getTranscript() - Invalid number exception message");
                                    

        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(2, DEPARTMENTS, NUMBERS, badCredits, GRADES, department, 
                                                   number, credits, grade), 
                 "Transcript.addCourse(2, DEPARTMENTS, NUMBERS, badCredits, GRADES, department," +
                                        "number, credits, grade)");
        assertEquals("Invalid credits", exception.getMessage(),
                  "Testing Transcript.addCourse() - Invalid credits exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTotalCredits(2, DEPARTMENTS, badCredits, department), 
                  "Transcript.getTotalCredits(2, DEPARTMENTS, badCredits, department)");
        assertEquals("Invalid credits", exception.getMessage(),
            "Testing Transcript.getTotalCredits() - Invalid credits exception message"); 
                 
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(2, DEPARTMENTS, badCredits, GRADES, department), 
                  "Transcript.calculateGPA(2, DEPARTMENTS, badCredits, GRADES, department)");
        assertEquals("Invalid credits", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Invalid credits exception message"); 
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(2, DEPARTMENTS, NUMBERS, badCredits, GRADES, 
                                           department),
              "Transcript.getTranscript(2, DEPARTMENTS, NUMBERS, badCredits, GRADES, department)");
        assertEquals("Invalid credits", exception.getMessage(),
                  "Testing Transcript.getTranscript() - Invalid credits exception message");
                                        
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department, 
                                       number, 0, grade), 
                  "Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department," +
                                        "number, 0, grade)");
        assertEquals("Cannot add invalid credits", exception.getMessage(),
                 "Testing Transcript.addCourse() - Cannot add invalid credits exception message"); 


        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(2, DEPARTMENTS, NUMBERS, CREDITS, badGrades, department, 
                                                   number, credits, grade), 
                  "Transcript.addCourse(2, DEPARTMENTS, NUMBERS, CREDITS, badGrades, department," +
                                        "number, credits, grade)");
        assertEquals("Invalid grade", exception.getMessage(),
                  "Testing Transcript.addCourse() - Invalid grade exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.calculateGPA(2, DEPARTMENTS, CREDITS, badGrades, department), 
                  "Transcript.calculateGPA(2, DEPARTMENTS, CREDITS, badGrades, department)");
        assertEquals("Invalid grade", exception.getMessage(),
            "Testing Transcript.calculateGPA() - Invalid grade exception message");
                  
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.getTranscript(2, DEPARTMENTS, NUMBERS, CREDITS, 
                                           badGrades, department),
              "Transcript.getTranscript(2, DEPARTMENTS, NUMBERS, CREDITS, badGrades, department)");
        assertEquals("Invalid grade", exception.getMessage(),
                 "Testing Transcript.getTranscript() - Invalid grade exception message");
                 
                 
        exception = assertThrows(IllegalArgumentException.class,
            () -> Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department,
                                       number, credits, null), 
                  "Transcript.addCourse(6, DEPARTMENTS, NUMBERS, CREDITS, GRADES, department," +
                                        "number, 0, null)");
        assertEquals("Cannot add invalid grade", exception.getMessage(),
                  "Testing Transcript.addCourse() - Cannot add invalid grade exception message");

    }
}
