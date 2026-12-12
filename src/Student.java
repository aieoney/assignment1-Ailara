public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;
    public Student(String name, String id, String major){
        this.name=name;
        this.id=id;
        this.major=major;
        this.gpa=0.0;
        this.credits=0;
    }
    //• Getters and setters for all fields
    public String getName(){
        return name;
    }
    public void setName(String newName){
        this.name=newName;
    }
    public String getId(){
        return id;
    }
    public void setId(String newId){
        this.id=newId;
    }
    public String getMajor(){
        return major;
    }
    public void setMajor(String newMajor){
        this.major=newMajor;
    }
    public double getGpa(){
        return gpa;
    }
    public void setGpa(double newGpa) {
        this.gpa=newGpa;
    }

    public int getCredits(){
        return credits;
    }
    public void setCredits(int newCredits){
        this.credits=newCredits;
    }
    //• addCredits(int c) — increases credits
    public void addCredits(int c){
        this.credits = this.credits + c;
    }
    //• updateGPA(double newGPA) — sets GPA
    public void updateGPA(double newGpa){
        this.gpa = newGpa;
    }
    //• isHonors() — true if GPA ≥ 3.5
    public boolean isHonors(){
        return this.gpa>=3.5;
    }
//• toString() — textual representation of the student
    @Override
    public String toString(){
        return "Student name -"+name +", id-" + id+ ", major-" + major +", GPA-"+gpa+", credits- "+credits;
    }

}
