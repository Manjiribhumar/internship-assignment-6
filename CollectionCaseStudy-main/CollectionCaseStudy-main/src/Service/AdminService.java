package Service;

import Entity.Student;
import Entity.Teacher;

import java.util.Scanner;

public class AdminService {



    Scanner sc = new Scanner(System.in);



    public Teacher registerTeacher() {

        System.out.println("Name of Teacher : ");
        String name = sc.nextLine();

        System.out.println("Grade : ");

       String grade =  sc.nextLine();
       int id  = Teacher.registrationNo;
       Teacher.registrationNo = Teacher.registrationNo + 1;

       Teacher teacher = new Teacher(id, name, grade);

       return teacher;
    }




    public Student registerStudent(Student student) {


        int roll = Student.registerationNo;
        Student.registerationNo = student.registerationNo + 1;

        student.setRollId(roll);

        return student;
    }




}
