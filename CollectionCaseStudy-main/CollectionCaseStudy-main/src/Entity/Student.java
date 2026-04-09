package Entity;

public class Student {

    public static int registerationNo = 100;

    private  int rollId;
     private String name;
     private short age;
     private String gender;
     private Integer marks;
     public Student(String name, short age, String gender) {
         this.name = name;
         this.age = age;
         this.gender = gender;
     }
     public Student(int rollId, String name, short age, String gender, Long marks) {
         this.rollId = rollId;

         this.name = name;
         this.age = age;
         this.gender = gender;

     }

     public String getName() {
         return name;
     }

    public void setName(String name) {
         this.name = name;
    }
    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {}

    public int getAge() {

         return age;
    }
   public void setRollId(int rollId) {
         this.rollId = rollId;
   }
   public String getGender() {
         return gender;
   }
    public int getRollId() {
         return rollId;
    }

public void setMarks(Integer marks) {
         this.marks = marks;
}
}
