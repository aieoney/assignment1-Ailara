public class Main {
    public static void main(String[] obj) {
        //Instantiate multiple Student objects
        Student[] students = {
                new Student("Aina", "256839", "Big Data Analyses"),
                new Student("Askar", "241240", "Big Data Analyses"),
                new Student("Dana", "268542", "Big Data Analyses"),
                new Student("Maya", "261512", " Media Technology"),
                new Student("Syrym", "205411", "Computer Science")
        };
        // Modify their GPAs and credits
        double[] gpas = {4.0, 3.8, 3.9, 3.9, 3.5};
        int[] credits = {30, 35, 25, 30, 35};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }

        //Print details via toString()
        System.out.println("Students:");
        for (Student student : students) {
            System.out.println(student.toString());
        }

        //Create a Course object and insert students
        Course course = new Course("Calculus", "Ms.Diana", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        //Print highest-credit student and average GPA
        System.out.println(course);

        Student highest = course.highestCreditStudent();
        System.out.println("highest-credit student: " + highest.getName());
        Student top = getTopStudent(students);
        int honors = countHonors(students);
        int total = totalCredits(students);
        System.out.println("Highest GPA: " + top.getName());
        System.out.println("Honors students: " + honors);
        System.out.println("Total credits: " + total);
    }

    //Student Array Processing
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (Student student : arr) {
            if (student.getGpa() > top.getGpa()) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student student : arr) {
            if (student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student student : arr) {
            total = total + student.getCredits();
        }
        return total;
    }
}