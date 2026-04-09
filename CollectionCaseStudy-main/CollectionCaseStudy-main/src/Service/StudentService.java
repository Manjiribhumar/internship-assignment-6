package Service;

import Entity.Student;

import java.util.*;

public class StudentService {

    public Queue<Student> studentQueue = new ArrayDeque<>();


    Scanner sc = new Scanner(System.in);


    public void requestStudentRegisteration(){

        System.out.println("Enter Student name : ");
        String name = sc.nextLine();
        System.out.println("Enter Student age :");
        short age = sc.nextShort();
        System.out.println("Enter Student gender : ");
        String gender = sc.next();


         Student student = new Student(name,age,gender);
         studentQueue.add(student);

    }




}
