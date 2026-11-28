package student;

//Modify the code below
public class Student {
    //Creating attributes
    private String studentId;
    private String name;
    private int grade;
    private boolean isPassing;

    // Creaating le constructor
    public Student(String studentId, String name, int grade){
        if (grade <0 || grade >100) {
            System.out.println("Grade must be between 0-100"); 
        }
        if (grade >= 50){
            isPassing = true;
        }
        else{
            isPassing = false;
        }
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    //Le getters
    public String getStudentId() {
        return this.studentId;
    }


    public String getName() {
        return this.name;
    }


    public int getGrade() {
        return this.grade;
    }


    public boolean isPassing() {
        return this.isPassing;
    }

    public int setGrade(int newGrade){
        boolean isPassing;
        if (newGrade <0 || newGrade >100) {
            System.out.println("Grade must be between 0-100"); 
            newGrade = this.grade;
        }
        if (newGrade >= 50){
            isPassing = true;
        }
        else{
            isPassing = false;
        }
        this.grade = newGrade;
        this.isPassing = isPassing;
        return this.grade;
    }

    public void displayInfo(){
        System.out.println("StudentID: " + this.studentId);
        System.out.println("Name: " + this.name);
        System.out.println("Grade: " + this.grade);
        System.out.println("Is Passing?: " + this.isPassing);

    }

    public static void main(String[] args) {

    }
}
