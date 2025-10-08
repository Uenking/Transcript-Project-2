public class Transcript {
/**
 * 
 *Main method descrption
 * 
 * @param args
 */
public static void main(String[] args) {
    
}
    
// Returns true, if grade is "A+", "A", "A-", "B+", "B", "B-",
// "C+", "C", "C-", "D+", "D", "D-", "F" , "S", or "U" 
// Return false, if grade is null or not one of the strings
// listed above
//
public static boolean isValidGrade(String grade) {

    return false;
}

// Adds the department, number, numberOfCredits and grade to the 
// departments, numbers, credits, and grades arrays, 
// respectively, at the numberOfCourses index, and 
// then increments and returns the numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Negative number of courses",
// if numberOfCourses is negative
//
// Throws an IllegalArgumentException with the message, "Null departments", 
// if departments is null
//
// Throws an IllegalArgumentException with the message, "Null numbers",
// if numbers is null
//
// Throws an IllegalArgumentException with the message, "Null credits", 
// if credits is null
//
// Throws an IllegalArgumentException with the message, "Null grades", 
// if grades is null
//
// Throws an IllegalArgumentException with the message, "No room for department",
// if numberOfCourses is greater than or equal to departments.length
//
// Throws an IllegalArgumentException with the message, "No room for number",
// if numberOfCourses is greater than or equal to numbers.length
//
// Throws an IllegalArgumentException with the message, "No room for credits",
// if numberOfCourses is greater than or equal to credits.length
//
// Throws an IllegalArgumentException with the message, "No room for grade",
// if numberOfCourses is greater than or equal to grades.length
//
// Throws an IllegalArgumentException with the message, "Null department",
// if a department with index < numberOfCourses is null
//
// Throws an IllegalArgumentException with the message, "Invalid number",
// if a number with index < numberOfCourses is not positive
//
// Throws an IllegalArgumentException with the message, "Invalid credits",
// if a credits value with index < numberOfCourses is not an integer
// between 1 and 5
//
// Throws an IllegalArgumentException with the message, "Invalid grade",
// if a grade with index < numberOfCourses is null or not a string that exactly matches 
// "A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F" , "S", or "U" 
//
// Throws an IllegalArgumentException with the message, "Cannot add null department",
// if department is null
//
// Throws an IllegalArgumentException with the message, "Cannot add invalid number",
// if number is not positive
//
// Throws an IllegalArgumentException with the message, "Cannot add invalid credits",
// if numberOfCredits is not an integer between 1 and 5
//
// Throws an IllegalArgumentException with the message, "Cannot add invalid grade",
// if grade is null or not a string that exactly matches "A+", "A", "A-", "B+", "B", 
// "B-", "C+", "C", "C-", "D+", "D", "D-", "F" , "S", or "U" 
//
// NOTE: You must check for these error conditions in the order given above.
public static int addCourse(int numberOfCourses, String[] departments, int[] numbers, 
                            int[] credits, String[] grades, String department, 
                            int number, int numberOfCredits, String grade) {

        
        return 0;
                           
}
// If department is "All", calculates and returns the total credits for all courses. 
// Otherwise, calculates and returns the total credits for all courses whose department
// is exactly the same as the given department.
// If numberOfCourses is 0 or the given department is not "All" and no course department
// matches the given department, 0 is returned.
//
// Throws an IllegalArgumentException with the message, "Negative number of courses",
// if numberOfCourses is negative
//
// Throws an IllegalArgumentException with the message, "Null departments", 
// if departments is null
//
// Throws an IllegalArgumentException with the message, "Null credits", 
// if credits is null
//
// Throws an IllegalArgumentException with the message, "Too few departments",
// if departments.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Too few credits",
// if credits.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Null department",
// if a department with index < numberOfCourses is null
//
// Throws an IllegalArgumentException with the message, "Invalid credits",
// if a credits value with index < numberOfCourses is not an integer
// between 1 and 5
//
// Throws an IllegalArgumentException with the message, "Cannot match null department",
// if department is null
//
// NOTE: You must check for these error conditions in the order given above.
public static int getTotalCredits(int numberOfCourses, String[] departments,
                                  int[] credits, String department) {

        return 0;

}

// If department is "All", calculates and returns the GPA for all courses. 
// Otherwise, calculates and returns the GPA for all courses whose department
// is exactly the same as the given department.
// If numberOfCourses is 0 or the given department is not "All" and no course department
// matches the given department, 0 is returned.
//
// Throws an IllegalArgumentException with the message, "Negative number of courses",
// if numberOfCourses is negative
//
// Throws an IllegalArgumentException with the message, "Null departments", 
// if departments is null
//
// Throws an IllegalArgumentException with the message, "Null credits", 
// if credits is null
//
// Throws an IllegalArgumentException with the message, "Null grades", 
// if grades is null
//
// Throws an IllegalArgumentException with the message, "Too few departments",
// if departments.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Too few credits",
// if credits.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Too few grades",
// if grades.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Null department",
// if a department with index < numberOfCourses is null
//
// Throws an IllegalArgumentException with the message, "Invalid credits",
// if a credits value with index < numberOfCourses is not an integer
// between 1 and 5
//
// Throws an IllegalArgumentException with the message, "Invalid grade",
// if a grade with index < numberOfCourses is null or not a string that 
// exactly matches "A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", 
// "D+", "D", "D-", "F" , "S", or "U" 
//
// Throws an IllegalArgumentException with the message, "Cannot match null department",
// if department is null
//
// NOTE: You must check for these error conditions in the order given above.
public static double calculateGPA(int numberOfCourses, String[] departments,
                                  int[] credits, String[] grades, String department) {

        return 0;

}
// Returns a formatted version of the transcript that contains a String for each course 
// followed by a newline character. 
// If the given department is "All", all courses are included, 
// Otherwise, only courses whose departments exactly match the given department are included.
// If numberOfCourses is 0 or the given department is not "All" and no course department
// matches the given department the empty string, "", is returned.
//
// NOTE that the  header is output by the main() method.
//
// Use the toString() method below to get a formatted String for each row of the transcript
// that contains the department, number, credits, and grade for each course
//
// Throws an IllegalArgumentException with the message, "Negative number of courses",
// if numberOfCourses is negative
//
// Throws an IllegalArgumentException with the message, "Null departments", 
// if departments is null
//
// Throws an IllegalArgumentException with the message, "Null numbers",
// if numbers is null
//
// Throws an IllegalArgumentException with the message, "Null credits", 
// if credits is null
//
// Throws an IllegalArgumentException with the message, "Null grades", 
// if grades is null
//
// Throws an IllegalArgumentException with the message, "Too few departments",
// if departments.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Too few numbers",
// if numbers.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Too few credits",
// if credits.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Too few grades",
// if grades.length is less than numberOfCourses
//
// Throws an IllegalArgumentException with the message, "Null department",
// if a department with index < numberOfCourses is null
//
// Throws an IllegalArgumentException with the message, "Invalid number",
// if a number with index < numberOfCourses is not positive
//
// Throws an IllegalArgumentException with the message, "Invalid credits",
// if a credits value with index < numberOfCourses is not an integer
// between 1 and 5
//
// Throws an IllegalArgumentException with the message, "Invalid grade",
// if a grade with index < numberOfCourses is null or not a string that 
// exactly matches "A+", "A", "A-", "B+", "B", "B-", "C+", "C", "C-", 
// "D+", "D", "D-", "F" , "S", or "U"
//
// Throws an IllegalArgumentException with the message, "Cannot match null department",
// if department is null
//
// NOTE: You must check for these error conditions in the order given above.
public static String getTranscript(int numberOfCourses, String[] departments, 
                                   int[] numbers, int[] credits, String[] grades,
                                   String department) {

        return " ";
                             
}
// Returns a formatted string for a row of a transcript
//
// NOTE: Use this method in the getTranscript() method
public static String toString(String department, int number, int credits,
                              String grade) {
    return String.format("%3s %3d    %1d      %-2s", department, number, credits, grade);
} 










}
