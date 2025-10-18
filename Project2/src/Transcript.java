import java.util.Scanner;

/**
 * This class allows the user to maintain a list of the courses they have taken and output a summary that lists their total credits for all courses, 
 * regardless of the grade, and their Grade Point Average
 * 
 * @author Thomas Uenking
 * 
 */
public class Transcript {

    /** 
    * The maximum number of courses that can be stored in a transcript.
    * Used to define the array size for course data.
    */
    public static final int MAX_COURSES = 50;
    /**
     * The minimum number of credits allowed for any course.
     * Courses with fewer credits than this value are considered invalid.
     */
    public static final int MIN_CREDITS = 1;

    /**
     * The maximum number of credits allowed for any course.
     * Courses with more credits than this value are considered invalid.
     */
    public static final int MAX_CREDITS = 5;

    /**
     * Main method that prints out the user interface and prompts the user
     * to select an option regarding their transcript
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] departments = new String[MAX_COURSES];
        int[] numbers = new int[MAX_COURSES];
        int[] credits = new int[MAX_COURSES];
        String[] grades = new String[MAX_COURSES];

        int numberOfCourses = 0;
        char option =' ';

        do {
            System.out.println();
            System.out.println("Transcript - Please choose an option.");
            System.out.println();
            System.out.println();
            System.out.println("C - Course");
            System.out.println();
            System.out.println("T - Transcript");
            System.out.println();
            System.out.println("S - Summary");
            System.out.println();
            System.out.println("Q - Quit");
            System.out.println();
            System.out.println();
            System.out.print("Option: ");

            String line = input.next().trim().toUpperCase();
            if (line.length() != 1) {
                System.out.println("Invalid option");
                continue;
            }

            option = line.charAt(0);
            System.out.println();

            switch (option) {
                case 'C':
                    if (numberOfCourses >= MAX_COURSES) {
                        System.out.println("Transcript is full");
                        break;
                    }

                    System.out.print("Department: ");
                    String dept = input.next();

                    System.out.print("Number: ");
                    int num = input.nextInt();
                    if (num <= 0) {
                        System.out.println("Invalid number");
                        break;
                    }

                    System.out.print("Credits: ");
                    int credit = input.nextInt();
                    if (credit < MIN_CREDITS || credit > MAX_CREDITS) {
                        System.out.println("Invalid credits");
                        break;
                    }

                    System.out.print("Grade: ");
                    String grade = input.next().toUpperCase();
                    if (!isValidGrade(grade)) {
                        System.out.println("Invalid grade");
                        break;
                    }

                    numberOfCourses = addCourse(numberOfCourses, departments, numbers, credits, grades,
                            dept, num, credit, grade);
                    break;

                case 'T':
                    System.out.print("Department/All: ");
                    String transDept = input.next();
                    System.out.println("Dept Num Credits Grade");
                    System.out.print(getTranscript(numberOfCourses, departments, numbers, credits, grades, transDept));
                    break;

                case 'S':
                    System.out.print("Department/All: ");
                    String sumDept = input.next();
                    int totalCredits = getTotalCredits(numberOfCourses, departments, credits, sumDept);
                    double gpa = calculateGPA(numberOfCourses, departments, credits, grades, sumDept);
                    System.out.printf("Total Credits = %d%n", totalCredits);
                    System.out.printf("GPA = %.3f%n", gpa);
                    break;

                case 'Q':
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option");
            }

            System.out.println();
        } while (option != 'Q');

        input.close();
    }

    /**
     * Validates if a grade can be accepted
     * 
     * @param grade the letter grade to validate
     * @return true if the grade is valid
     * false otherwise
     */
    public static boolean isValidGrade(String grade) {
        if (grade == null) return false;
        String[] validGrades = {"A+", "A", "A-", "B+", "B", "B-",
                "C+", "C", "C-", "D+", "D", "D-", "F", "S", "U"};
        for (String g : validGrades) {
            if (g.equals(grade)) return true;
        }
        return false;
    }

    /**
     * Adds a course to the transcript after validating input.
     * 
     * @param numberOfCourses current number of courses
     * @param departments array of department names
     * @param numbers array of course numbers
     * @param credits array of course credit values
     * @param grades array of course grades 
     * @param department department name of the new course
     * @param number course number
     * @param numberOfCredits credit hours for the course 
     * @param grade letter grade for the course
     * @return the updated number of courses
     * @throws IllegalArgumentException if any argument is invalid or arrays are full
     */
    public static int addCourse(int numberOfCourses, String[] departments, int[] numbers,
                                int[] credits, String[] grades, String department,
                                int number, int numberOfCredits, String grade) {

        if (numberOfCourses < 0) throw new IllegalArgumentException("Negative number of courses");
        if (departments == null) throw new IllegalArgumentException("Null departments");
        if (numbers == null) throw new IllegalArgumentException("Null numbers");
        if (credits == null) throw new IllegalArgumentException("Null credits");
        if (grades == null) throw new IllegalArgumentException("Null grades");

        if (numberOfCourses >= departments.length) throw new IllegalArgumentException("No room for department");
        if (numberOfCourses >= numbers.length) throw new IllegalArgumentException("No room for number");
        if (numberOfCourses >= credits.length) throw new IllegalArgumentException("No room for credits");
        if (numberOfCourses >= grades.length) throw new IllegalArgumentException("No room for grade");

        for (int i = 0; i < numberOfCourses; i++) {
            if (departments[i] == null) throw new IllegalArgumentException("Null department");
            if (numbers[i] <= 0) throw new IllegalArgumentException("Invalid number");
            if (credits[i] < MIN_CREDITS || credits[i] > MAX_CREDITS) throw new IllegalArgumentException("Invalid credits");
            if (!isValidGrade(grades[i])) throw new IllegalArgumentException("Invalid grade");
        }

        if (department == null) throw new IllegalArgumentException("Cannot add null department");
        if (number <= 0) throw new IllegalArgumentException("Cannot add invalid number");
        if (numberOfCredits < MIN_CREDITS || numberOfCredits > MAX_CREDITS) throw new IllegalArgumentException("Cannot add invalid credits");
        if (!isValidGrade(grade)) throw new IllegalArgumentException("Cannot add invalid grade");

        departments[numberOfCourses] = department;
        numbers[numberOfCourses] = number;
        credits[numberOfCourses] = numberOfCredits;
        grades[numberOfCourses] = grade;

        return numberOfCourses + 1;
    }

    /**
     * Calculates the total credits for all or selected department courses
     * 
     * @param numberOfCourses current number of courses recorded
     * @param departments array of department names
     * @param credits array of credit values
     * @param department department filter
     * @return total number of credits matching the filter
     * @throws IllegalArgumentException if input arrays or department are invalid
     */
    public static int getTotalCredits(int numberOfCourses, String[] departments,
                                      int[] credits, String department) {

        if (numberOfCourses < 0) throw new IllegalArgumentException("Negative number of courses");
        if (departments == null) throw new IllegalArgumentException("Null departments");
        if (credits == null) throw new IllegalArgumentException("Null credits");
        if (departments.length < numberOfCourses) throw new IllegalArgumentException("Too few departments");
        if (credits.length < numberOfCourses) throw new IllegalArgumentException("Too few credits");
        if (department == null) throw new IllegalArgumentException("Cannot match null department");

        int total = 0;
        for (int i = 0; i < numberOfCourses; i++) {
            if (departments[i] == null) throw new IllegalArgumentException("Null department");
            if (credits[i] < MIN_CREDITS || credits[i] > MAX_CREDITS) throw new IllegalArgumentException("Invalid credits");
            if (department.equalsIgnoreCase("All") || departments[i].equals(department)) {
                total += credits[i];
            }
        }
        return total;
    }

    /**
     * Calculates the Grade Point Average for all or selected department courses.
     *
     * @param numberOfCourses number of courses recorded
     * @param departments array of department names
     * @param credits array of credit hours
     * @param grades array of letter grades
     * @param department department filter
     * @return GPA as a double, rounded to three decimal places
     * @throws IllegalArgumentException if input validation fails
     */
    public static double calculateGPA(int numberOfCourses, String[] departments,
                                      int[] credits, String[] grades, String department) {

        if (numberOfCourses < 0) throw new IllegalArgumentException("Negative number of courses");
        if (departments == null) throw new IllegalArgumentException("Null departments");
        if (credits == null) throw new IllegalArgumentException("Null credits");
        if (grades == null) throw new IllegalArgumentException("Null grades");
        if (departments.length < numberOfCourses) throw new IllegalArgumentException("Too few departments");
        if (credits.length < numberOfCourses) throw new IllegalArgumentException("Too few credits");
        if (grades.length < numberOfCourses) throw new IllegalArgumentException("Too few grades");
        if (department == null) throw new IllegalArgumentException("Null department");

        double totalPoints = 0;
        int totalGradedCredits = 0;

        for (int i = 0; i < numberOfCourses; i++) {
            if (departments[i] == null) throw new IllegalArgumentException("Null department");
            if (credits[i] < MIN_CREDITS || credits[i] > MAX_CREDITS) throw new IllegalArgumentException("Invalid credits");
            if (!isValidGrade(grades[i])) throw new IllegalArgumentException("Invalid grade");

            if (department.equalsIgnoreCase("All") || departments[i].equals(department)) {
                if (!grades[i].equals("S") && !grades[i].equals("U")) {
                    totalPoints += credits[i] * getGradePoints(grades[i]);
                    totalGradedCredits += credits[i];
                }
            }
        }

        return totalGradedCredits == 0 ? 0.0 
       : Math.round((totalPoints / totalGradedCredits) * 1000.0) / 1000.0;

    }

    /**
     * Returns a formatted string of courses matching a given department or all courses.
     *
     * @param numberOfCourses number of courses recorded
     * @param departments array of department names
     * @param numbers array of course numbers
     * @param credits array of credit values
     * @param grades array of course grades
     * @param department department filter ("All" for all departments)
     * @return formatted string containing each course line
     * @throws IllegalArgumentException if validation fails
     */   
    public static String getTranscript(int numberOfCourses, String[] departments,
                                       int[] numbers, int[] credits, String[] grades,
                                       String department) {

        if (numberOfCourses < 0) throw new IllegalArgumentException("Negative number of courses");
        if (departments == null) throw new IllegalArgumentException("Null departments");
        if (numbers == null) throw new IllegalArgumentException("Null numbers");
        if (credits == null) throw new IllegalArgumentException("Null credits");
        if (grades == null) throw new IllegalArgumentException("Null grades");
        if (departments.length < numberOfCourses) throw new IllegalArgumentException("Too few departments");
        if (numbers.length < numberOfCourses) throw new IllegalArgumentException("Too few numbers");
        if (credits.length < numberOfCourses) throw new IllegalArgumentException("Too few credits");
        if (grades.length < numberOfCourses) throw new IllegalArgumentException("Too few grades");
        if (department == null) throw new IllegalArgumentException("Null department");

        String result = "";

        for (int i = 0; i < numberOfCourses; i++) {
            if (departments[i] == null) throw new IllegalArgumentException("Null department");
            if (numbers[i] <= 0) throw new IllegalArgumentException("Invalid number");
            if (credits[i] < MIN_CREDITS || credits[i] > MAX_CREDITS) throw new IllegalArgumentException("Invalid credits");
            if (!isValidGrade(grades[i])) throw new IllegalArgumentException("Invalid grade");

            if (department.equalsIgnoreCase("All") || departments[i].equals(department)) {
                result += toString(departments[i], numbers[i], credits[i], grades[i]) + "\n";
            }
        }

        return result;
    }

    /**
     * Formats a course into a standard line of text showing department, number,
     * credits, and grade.
     *
     * @param department department name
     * @param number course number
     * @param credits number of credit hours
     * @param grade letter grade
     * @return formatted string representation of the course
     */
    public static String toString(String department, int number, int credits, String grade) {
        return String.format("%3s %3d    %1d      %-2s", department, number, credits, grade);
    }

    private static double getGradePoints(String grade) {
        return switch (grade) {
            case "A+" -> 4.333;
            case "A" -> 4.0;
            case "A-" -> 3.667;
            case "B+" -> 3.333;
            case "B" -> 3.0;
            case "B-" -> 2.667;
            case "C+" -> 2.333;
            case "C" -> 2.0;
            case "C-" -> 1.667;
            case "D+" -> 1.333;
            case "D" -> 1.0;
            case "D-" -> 0.667;
            case "F" -> 0.0;
            default -> 0.0;
        };
    }
}
