package Entity;

public class Teacher {
    public static int registrationNo = 100;

     public final int id;
    private String name;
    private String grade;
    public Teacher(int id, String name, String grade) {

        this.id = id;
        this.name = name;
        this.grade = grade;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
