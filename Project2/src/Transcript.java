import java.util.Scanner;

public class Transcript {

    public static final int MAX_COURSES = 50;

    /**
     * Main method description
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] departments = new String[MAX_COURSES];
        int[] numbers = new int[MAX_COURSES];
        int[] credits = new int[MAX_COURSES];
        String[] grades = new String[MAX_COURSES];

        int numberOfCourses = 0;
        char option;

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

            String line = input.next();
            option = Character.toUpperCase(line.charAt(0));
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
                    if (credit < 1 || credit > 5) {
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

    public static boolean isValidGrade(String grade) {
        if (grade == null) return false;
        String[] validGrades = {"A+", "A", "A-", "B+", "B", "B-",
                "C+", "C", "C-", "D+", "D", "D-", "F", "S", "U"};
        for (String g : validGrades) {
            if (g.equals(grade)) return true;
        }
        return false;
    }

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
            if (credits[i] < 1 || credits[i] > 5) throw new IllegalArgumentException("Invalid credits");
            if (!isValidGrade(grades[i])) throw new IllegalArgumentException("Invalid grade");
        }

        if (department == null) throw new IllegalArgumentException("Cannot add null department");
        if (number <= 0) throw new IllegalArgumentException("Cannot add invalid number");
        if (numberOfCredits < 1 || numberOfCredits > 5) throw new IllegalArgumentException("Cannot add invalid credits");
        if (!isValidGrade(grade)) throw new IllegalArgumentException("Cannot add invalid grade");

        departments[numberOfCourses] = department;
        numbers[numberOfCourses] = number;
        credits[numberOfCourses] = numberOfCredits;
        grades[numberOfCourses] = grade;

        return numberOfCourses + 1;
    }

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
            if (credits[i] < 1 || credits[i] > 5) throw new IllegalArgumentException("Invalid credits");
            if (department.equalsIgnoreCase("All") || departments[i].equals(department)) {
                total += credits[i];
            }
        }
        return total;
    }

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
            if (credits[i] < 1 || credits[i] > 5) throw new IllegalArgumentException("Invalid credits");
            if (!isValidGrade(grades[i])) throw new IllegalArgumentException("Invalid grade");

            if (department.equalsIgnoreCase("All") || departments[i].equals(department)) {
                if (!grades[i].equals("S") && !grades[i].equals("U")) {
                    totalPoints += credits[i] * getGradePoints(grades[i]);
                    totalGradedCredits += credits[i];
                }
            }
        }

        return totalGradedCredits == 0 ? 0.0 : totalPoints / totalGradedCredits;
    }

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
            if (credits[i] < 1 || credits[i] > 5) throw new IllegalArgumentException("Invalid credits");
            if (!isValidGrade(grades[i])) throw new IllegalArgumentException("Invalid grade");

            if (department.equalsIgnoreCase("All") || departments[i].equals(department)) {
                result += toString(departments[i], numbers[i], credits[i], grades[i]) + "\n";
            }
        }

        return result;
    }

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
