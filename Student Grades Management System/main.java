package h_w_1;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        final int maxstudents = 100;

        String[] studentIds = new String[maxstudents];
        String[] studentNames = new String[maxstudents];
        int[] studentGrades = new int[maxstudents];

        int studentCount = 0;
        ArrayBag<Integer> grades = new ArrayBag<>();
        String[] categoryNames = {
            "Fail", "Pass", "Good", "Very Good", "Excellent"
        };

        int[][] gradeCategories = {
            {0, 59, 0},
            {60, 69, 0},
            {70, 79, 0},
            {80, 89, 0},
            {90, 100, 0}
        };

        do {
            System.out.println("\n===== Student Grades Management System =====");
            System.out.println("1. Add a new student record");
            System.out.println("2. Display all student records");
            System.out.println("3. Search for a student by Student ID");
            System.out.println("4. Remove a student record");
            System.out.println("5. Clear the input fields");
            System.out.println("6. Display the total number of student records");
            System.out.println("7. Calculate average, highest, and lowest grades");
            System.out.println("8. Display students in each grade category");
            System.out.println("9. Display a chart showing the distribution of student grades.");
            System.out.println("10. Exit");
            System.out.println("11. Check frequency of a grade");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1: {
                    if (studentCount == maxstudents) {
                        System.out.println("Cannot add more students. The student arrays are full.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    String id = input.nextLine().trim();

                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine().trim();

                    System.out.print("Enter Grade: ");
                    int grade = input.nextInt();
                    input.nextLine();

                    if (id.isEmpty() || name.isEmpty()) {
                        System.out.println("Student ID and name cannot be empty.");
                        break;
                    }

                    boolean duplicateId = false;

                    for (int i = 0; i < studentCount; i++) {
                        if (studentIds[i].equals(id)) {
                            duplicateId = true;
                            break;
                        }
                    }

                    if (duplicateId) {
                        System.out.println("This Student ID already exists.");
                        break;
                    }

                    if (grade < 0 || grade > 100) {
                        System.out.println("Grade must be between 0 and 100.");
                        break;
                    }

                    Student student = new Student(id, name, grade);

                    if (grades.add(student.getGrade())) {
                        studentIds[studentCount] = student.getStudentId();
                        studentNames[studentCount] = student.getStudentName();
                        studentGrades[studentCount] = student.getGrade();
                        studentCount++;

                        System.out.println("Student added successfully.");
                    }

                    break;
                }

                case 2: {
                    if (studentCount == 0) {
                        System.out.println("There are no student records to display.");
                        break;
                    }

                    System.out.println("Student ID\tStudent Name\tGrade");

                    for (int i = 0; i < studentCount; i++) {
                        System.out.println(
                                studentIds[i] + "\t\t"
                                + studentNames[i] + "\t\t"
                                + studentGrades[i]
                        );
                    }

                    break;
                }

                case 3: {
                    if (studentCount == 0) {
                        System.out.println("There are no student records to search.");
                        break;
                    }

                    System.out.print("Enter Student ID to search: ");
                    String searchId = input.nextLine().trim();

                    boolean found = false;

                    for (int i = 0; i < studentCount; i++) {
                        if (studentIds[i].equals(searchId)) {
                            System.out.println("Student found:");
                            System.out.println("ID: " + studentIds[i]);
                            System.out.println("Name: " + studentNames[i]);
                            System.out.println("Grade: " + studentGrades[i]);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("No student was found with that ID.");
                    }

                    break;
                }

                case 4: {
                    if (studentCount == 0) {
                        System.out.println("There are no student records to remove.");
                        break;
                    }

                    System.out.print("Enter Student ID to remove: ");
                    String removeId = input.nextLine().trim();

                    boolean found = false;

                    for (int i = 0; i < studentCount; i++) {
                        if (studentIds[i].equals(removeId)) {
                            grades.remove(studentGrades[i]);

                            for (int j = i; j < studentCount - 1; j++) {
                                studentIds[j] = studentIds[j + 1];
                                studentNames[j] = studentNames[j + 1];
                                studentGrades[j] = studentGrades[j + 1];
                            }

                            studentIds[studentCount - 1] = null;
                            studentNames[studentCount - 1] = null;
                            studentGrades[studentCount - 1] = 0;

                            studentCount--;
                            found = true;

                            System.out.println("Student removed successfully.");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("No student was found with that ID.");
                    }

                    break;
                }

                case 5:
                    System.out.println("ما درسته");
                    break;

                case 6: {
                    System.out.println("Total number of student records: " + grades.size());
                    break;
                }

                case 7: {
                    if (studentCount == 0) {
                        System.out.println("There are no student records to calculate statistics.");
                        break;
                    }

                    int sum = 0;
                    int highest = studentGrades[0];
                    int lowest = studentGrades[0];

                    for (int i = 0; i < studentCount; i++) {
                        int grade = studentGrades[i];

                        sum += grade;

                        if (grade > highest) {
                            highest = grade;
                        }

                        if (grade < lowest) {
                            lowest = grade;
                        }
                    }

                    double average = (double) sum / studentCount;

                    System.out.println("Average grade: " + average);
                    System.out.println("Highest grade: " + highest);
                    System.out.println("Lowest grade: " + lowest);

                    break;
                }

                case 8: {
                    for (int i = 0; i < gradeCategories.length; i++) {
                        gradeCategories[i][2] = 0;
                    }

                    for (int i = 0; i < studentCount; i++) {
                        int grade = studentGrades[i];

                        for (int category = 0; category < gradeCategories.length; category++) {
                            if (grade >= gradeCategories[category][0]
                                    && grade <= gradeCategories[category][1]) {
                                gradeCategories[category][2]++;
                                break;
                            }
                        }
                    }

                    System.out.println("Students in each grade category:");

                    for (int category = 0; category < gradeCategories.length; category++) {
                        System.out.println(
                                categoryNames[category] + ": "
                                + gradeCategories[category][2] + " student(s)"
                        );
                    }

                    break;
                }

                case 9:
                    System.out.println(" ما درسته ");
                    break;

                case 10: {
                    System.out.println("Program ended.");
                    break;
                }
                case 11: {
                    System.out.print("Enter grade to check: ");
                    int selectedGrade = input.nextInt();

                    int frequency = grades.frequencyOf(selectedGrade);

                    System.out.println(
                            "Grade " + selectedGrade
                            + " appears " + frequency + " times."
                    );

                    break;
                }

                default:
                    System.out.println("Invalid choice. Choose a number from 1 to 11.");
            }

        } while (choice != 10);

        input.close();
    }
}
