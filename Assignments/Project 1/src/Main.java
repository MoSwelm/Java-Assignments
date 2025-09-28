import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello and welcome for Student grades program!");

        for (int i=0; i<10; i++) {
            System.out.print("*");
        }

        System.out.print("\n Please Enter Number of Students : ");
        Scanner input = new Scanner(System.in);
        int numberOfStudents = input.nextInt();
        Student[] students = new Student[numberOfStudents];



        for (int i=0; i < numberOfStudents; i++) {
            students[i] = new Student();

            System.out.print("Enter Name of Student " + (i+1) + ": ");
            students[i].setName(input.next());
            System.out.print("Enter ID of Student " + (i+1) + ": ");
            students[i].setId(input.nextInt());
            System.out.print("Enter Grade 1 of Student " + (i+1) + ": ");
            students[i].setGrade1(input.nextDouble());
            System.out.print("Enter Grade 2 of Student " + (i+1) + ": ");
            students[i].setGrade2(input.nextDouble());
            System.out.print("Enter Grade 3 of Student " + (i+1) + ": ");
            students[i].setGrade3(input.nextDouble());
        }

        System.out.println("<<<<<<<< System Report >>>>>>");
        printSummary(students);
    }
        public static void printSummary(Student[] students) {
            for (int i=0; i < students.length; i++) {

                System.out.println("Name of Student " + (i+1) + ": " + students[i].getName());

                System.out.println("ID of Student " + (i+1) + ": " + students[i].getId());

                System.out.println("Enter Grade 1 of Student " + (i+1) + ": " + students[i].getGrade1());

                System.out.println("Enter Grade 2 of Student " + (i+1) + ": " + students[i].getGrade2());

                System.out.println("Enter Grade 3 of Student " + (i+1) + ": " + students[i].getGrade3());

                System.out.println("Average Grades of Student " + (i+1) + ": " + students[i].getAvgGrade());

                System.out.println(students[i].isPassed());
                System.out.println("<<<<<<<<<<<<<>>>>>>>>>>>>>>");
            }
        }
}