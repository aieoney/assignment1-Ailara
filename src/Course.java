public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
//Constructor
    public Course(String courseName,String instructor, int arrSize){
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[arrSize];
    }
    //Required Methods
    //• addStudent(Student s, int index) — inserts into array
    public void addStudent(Student s, int index){
        students[index]= s ;
    }
    //courseAverageGPA() — compute average GPA
    public double courseAverageGPA(){
        double total=0.0;
        int count=0;
        for(Student student: students){
            total = total + student.getGpa();
            count++;
        }
        return total/count;
    }
    //• highestCreditStudent() — return student with max credits
    public Student highestCreditStudent(){
        Student highest=null;
        for(Student student: students){
            if(highest == null ||student.getCredits() > highest.getCredits()){
                highest = student;
            }
        }
        return highest;
    }
//• toString() — return course summar
    @Override
    public String toString() {
        return "Course name- "+courseName+", instructor-"+instructor+", average GPA- "+courseAverageGPA();
    }
}