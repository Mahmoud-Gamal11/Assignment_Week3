import java.util.Scanner;

public class Student_Management_System {
    static Scanner in = new Scanner(System.in);

    static double readGrade(){
        double grade;

        while (true){
            grade=in.nextDouble();

            if (grade>=0&&grade<=100)
                return grade;

            System.out.println("Invalid grade! Enter a grade between 0 and 100: ");
        }
    }

    static int readStudentCount(){
        int n ;
        while (true){
            n=in.nextInt();
            if (n>0){
                return n;
            }
            System.out.print("Invalid number! Enter a number greater than 0: ");
        }
    }

    static void displayStudents(Student[] students){
        if (students.length==0){
            System.out.println("No Student Found ");
            return;
        }
        for (Student s : students){
            s.display();
        }
    }

    static void calculateAverage(Student [] students){
        double sum=0;

        for (Student s :students){
            sum+= s.getFinalGrade();
        }
        double avg = sum/students.length;

        System.out.printf("Average Grade = %.2f\n", avg);
    }

    static  void highestGrade (Student [] students){
        Student highest = students[0];

        for (int i =1;i<students.length;i++){
            if (students[i].getFinalGrade()>highest.getFinalGrade()){
                highest=students[i];
            }
        }
        System.out.println("Highest Grade Student:");

        highest.display();
    }

    static  void searchByID (Student [] students){
        System.out.print("Enter student id : ");
        int id = in.nextInt();

        for (Student s : students){
            if (s.id==id){
                System.out.println("Student Found . ");
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found .");
    }

    static void countPassFail(Student [] students){
        int pass=0;
        int fail =0;
        for (Student s :students){
            if (s.isPassed()){
                pass++;
            }else
                fail++;
        }
        System.out.println("Passed Students : " + pass);
        System.out.println("Failed Students : " + fail);

    }

    static void sortStudents (Student [] students){
        for (int i =0 ;i<students.length-1;i++){
            for (int j =0;j<students.length-1-i;j++){
                if (students[j].getFinalGrade()<students[j+1].getFinalGrade()){
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }

        System.out.println("Students sorted successfully.");
    }

    public static void main(String [] args){
        System.out.print("Enter Number of Students :  ");
        int n = readStudentCount();
        Student[] students=new Student[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter ID: ");
            int id = in.nextInt();

            in.nextLine();

            System.out.print("Enter Name: ");
            String name = in.nextLine();

            System.out.print("Enter Subject 1 Grade: ");
            double g1 = readGrade();

            System.out.print("Enter Subject 2 Grade: ");
            double g2 = readGrade();

            students[i] = new Student(id, name, g1, g2);
        }

        int choice;

        do {
            System.out.println("\n==============================");
            System.out.println(" Student Management System");
            System.out.println("==============================");
            System.out.println("1. Display Students");
            System.out.println("2. Calculate Average Grade");
            System.out.println("3. Find Highest Grade");
            System.out.println("4. Search Student by ID");
            System.out.println("5. Count Passed & Failed Students");
            System.out.println("6. Sort Students By Grade");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice=in.nextInt();

            switch (choice){
                case 1->{
                    displayStudents(students);
                }
                case 2->{
                    calculateAverage(students);
                }
                case 3->{
                    highestGrade(students);
                }
                case 4->{
                    searchByID(students);
                }
                case 5->{
                    countPassFail(students);
                }
                case 6->{
                    sortStudents(students);
                    System.out.println("Students after sorting:");
                    for (Student s : students) {
                        System.out.println(s.name);
                        System.out.printf("Final Grade : %.2f\n", s.getFinalGrade());
                    }
                }
                case 0->{
                    System.out.println("Program Ended.");
                }
                default -> {
                    System.out.println("Invalid Input");
                }
            }
        }while (choice!=0);
    }
}