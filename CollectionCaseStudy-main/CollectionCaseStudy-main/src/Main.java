import Entity.Admin;
import Entity.Student;

import javax.sound.midi.Soundbank;
import javax.xml.crypto.Data;
import java.util.Comparator;
import java.util.Optional;
import java.util.Scanner;
import Data.SchoolData;
import Entity.Teacher;
import Service.AdminService;
import Service.StudentService;

import java.util.concurrent.ConcurrentHashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {



    /*
    Please refer the following case study.

A College or School needs a system to manage student records. The system should be able to:
Add students into the system.
Ensure that student IDs are unique (no duplicates).
Handle admission requests one by one in order.
Find students quickly using their roll number.
Allow multiple staff members to update grades safely at the same time.
Sort and filter students (by ID, name, age, marks, etc.).
Generate reports such as highest scorer, lowest scorer, average marks, and top 3 students.

Note:
Data should be maintained using the Java Collections Framework.
Use Comparable and Comparator for custom sorting.
Use the Stream API for filtering, aggregation, and analytics.
Use ConcurrentHashMap for thread safety in multi-threaded operations.

     */


    public static void main(String[] args) {
        SchoolData data = new SchoolData();
        AdminService adminService = new AdminService();
        StudentService studentService = new StudentService();


        System.out.println("Welcome to Student Management System");

try {

    boolean flag = true;
    while (flag) {
        System.out.println("Choose your Role : ");

        System.out.println("1 for Admin \n2 for Teacher \n3 for Student");
        Scanner sc = new Scanner(System.in);
        short choice = sc.nextShort();
        sc.nextLine();
        switch (choice) {

            case 1:
                System.out.println("Welcome as an Admin");
                System.out.println("Enter userName : ");
                String name = sc.nextLine();


                if (!Admin.userName.equals(name)) {
                    break;
                }
                System.out.println("Enter userPassword : ");
                String password = sc.nextLine();
                if (!Admin.password.equals(password)) {
                    break;
                }

                boolean flag2 = true;
                while (flag2) {

                    System.out.println("Choose the operation you want to perform : \n1 : Regiseter Student in School" +
                            "\n2 Register Teacher \n3 Get Student by Roll number \n4 Get Student Registeration Queue \n5 Get All Student Data\n6 Get Students by Age\n7 Exit");

                    Short choice2 = sc.nextShort();
                    sc.nextLine();

                    switch (choice2) {

                        case 1:
                            Student student = studentService.studentQueue.poll();
                            if (student != null) {
                                System.out.println("Student Name : " + student.getName());
                                System.out.println("Student Age : " + student.getAge());
                                System.out.println("Student Gender : " + student.getGender());
                                System.out.println("Do you want to register : (Y/N)");
                                if (sc.nextLine().equalsIgnoreCase("Y")) {

                                    Student registeredStudent = adminService.registerStudent(student);
                                    data.studentData.put(registeredStudent.getRollId(), registeredStudent);
                                    System.out.println("Student Name : " + student.getName());
                                    System.out.println("Roll no of Student : " + registeredStudent.getRollId());
                                    System.out.println("Student Age : " + student.getAge());
                                    System.out.println("Student Gender : " + student.getGender());

                                } else if (sc.nextLine().equalsIgnoreCase("N")) {
                                    System.out.println("Student Not Registered");
                                } else {
                                    System.out.println("Wrong Choice");
                                }
                            }
                            break;

                        case 2:
                            Teacher teacher = adminService.registerTeacher();
                            data.teacherData.put(teacher.id, teacher);
                            System.out.println("Id of Teacher is : " + teacher.id);
                            break;

                        case 3:
                            System.out.println("Get Student by Roll Number : ");
                            System.out.println("Enter Roll No : ");
                            int rollNo = sc.nextInt();
                            sc.nextLine();
                            Student student1 = data.studentData.get(rollNo);
                            System.out.println("Student Name : " + student1.getName());
                            System.out.println("Roll No : " + student1.getRollId());
                            System.out.println("Student Age : " + student1.getAge());
                            System.out.println("Student Gender : " + student1.getGender());
                            break;
                        case 4:
                            studentService.studentQueue.stream().forEach(student2 -> {
                                System.out.println("Student Name : " + student2.getName());
                                System.out.println("Roll No : " + student2.getRollId());
                                System.out.println("Student Age : " + student2.getAge());
                                System.out.println("Student Gender : " + student2.getGender());
                            });
                            break;
                        case 5:
                            data.studentData.values().forEach(schoolData -> {
                                System.out.println("Student Name : " + schoolData.getName());
                                System.out.println("Roll No : " + schoolData.getRollId());
                                System.out.println("Student Age : " + schoolData.getAge());
                                System.out.println("Student Gender : " + schoolData.getGender());

                            });
                            break;

                        case 6:

                            data.studentData.values().stream().sorted((o1, o2) -> o1.getAge() - o2.getAge()).forEach(student2 ->
                            {
                                System.out.println("Student Name : " + student2.getName());
                                System.out.println("Roll No : " + student2.getRollId());
                                System.out.println("Student Age : " + student2.getAge());
                                System.out.println("Student Gender : " + student2.getGender());
                            });
                            break;
                        case 7:
                            flag2 = false;
                            break;

                    }
                }


            case 2:
                System.out.println("Enter the id of the Teacher : ");
                Integer teacherId = sc.nextInt();
                sc.nextLine();
                Optional<Teacher> teacher = Optional.ofNullable(data.teacherData.get(teacherId));
                teacher.ifPresent(teacher1 -> {
                    System.out.println("Choose the operation you want to perform");
                    boolean choice1 = true;
                    while (choice1) {
                        System.out.println("1 Insert the marks of student \n" +
                                "2 Get Student List by Age\n" +
                                "3Get Student By Roll Number\n" +
                                "4Get the student sorted by marks in descending order \n" +
                                "5 Get Topper Student\n" +
                                "6 Get student with Lowest marks\n" +
                                "7 Get first three toppers\n" +
                                "8 Get Average Marks\n" +
                                "9 Exit");


                        int c = sc.nextInt();
                        switch (c) {
                            case 1:
                                System.out.println("Enter roll : ");
                                int rollNo = sc.nextInt();
                                sc.nextLine();
                                Optional<Student> student1 = Optional.ofNullable(data.studentData.get(rollNo));
                                student1.ifPresent(student -> {
                                    System.out.println("Enter the marks : ");
                                    int marks = sc.nextInt();
                                    if (marks < 100) {
                                        student.setMarks(marks);
                                    } else {
                                        System.out.println("Invalid marks entered");
                                    }

                                });
                                break;
                            case 2:
                                data.studentData.values().stream().sorted((o1, o2) -> o2.getAge() - o1.getAge()).forEach(student2 ->
                                {
                                    System.out.println("Student Name : " + student2.getName());
                                    System.out.println("Roll No : " + student2.getRollId());
                                    System.out.println("Student Age : " + student2.getAge());
                                    System.out.println("Student Gender : " + student2.getGender());
                                });
                                break;
                            case 3:
                                System.out.println("Get Student by Roll Number : ");
                                System.out.println("Enter Roll No : ");
                                int roll = sc.nextInt();
                                sc.nextLine();
                                Student student3 = data.studentData.get(roll);
                                System.out.println("Student Name : " + student3.getName());
                                System.out.println("Roll No : " + student3.getRollId());
                                System.out.println("Student Age : " + student3.getAge());
                                System.out.println("Student Gender : " + student3.getGender());
                                break;
                            case 4:
                                data.studentData.values().stream().sorted((o1, o2) -> o2.getMarks() - o1.getMarks()).forEach(student -> {
                                    System.out.println("Student Name : " + student.getName());
                                    System.out.println("Roll No : " + student.getRollId());
                                    System.out.println("Marks : " + student.getMarks());
                                });
                                break;

                            case 5:
                                data.studentData.values().stream().sorted((o1, o2) -> o2.getMarks() - o1.getMarks()).limit(1).forEach(student -> {
                                    System.out.println("Student Name : " + student.getName());
                                    System.out.println("Roll No : " + student.getRollId());
                                    System.out.println("Marks  : " + student.getMarks());
                                });
                                break;
                            case 6:
                                data.studentData.values().stream().sorted((o1, o2) -> o1.getMarks() - o2.getMarks()).limit(1).forEach(student -> {
                                    System.out.println("Student Name : " + student.getName());
                                    System.out.println("Roll No : " + student.getRollId());
                                    System.out.println("Marks :  " + student.getMarks());
                                });
                                break;
                            case 7:
                                data.studentData.values().stream()
                                        .sorted((o1, o2) -> {
                                            return o2.getMarks() - o1.getMarks();
                                        }).
                                        limit(3)
                                        .forEach(student -> {
                                            System.out.println("Student Name : " + student.getName());
                                            System.out.println("Roll No : " + student.getRollId());
                                            System.out.println("Marks :  " + student.getMarks());
                                        });
                                break;
                            case 8:
                                System.out.print("Average Marks of the students is  : ");
                                int sum = data.studentData.values().stream().filter(o -> o.getMarks() > 0).mapToInt(Student::getMarks).sum();
                                int count = Math.toIntExact(data.studentData.values().stream().filter(o -> o.getMarks() > 0).count());
                                double avg = (double) sum / count;
                                System.out.println(avg);
                                break;
                            case 9:
                                choice1 = false;
                                break;
                        }
                    }


                });


            case 3:
                System.out.println("Welcome to School\nTo register as a Student give the following details");
                System.out.println("Enter Name of the student : ");
                String n = sc.nextLine();
                System.out.println("Enter Age of the student : ");
                short a = sc.nextShort();
                sc.nextLine();
                System.out.println("Enter Gender of the student : ");
                String g = sc.nextLine();
                Student s = new Student(n, a, g);
                studentService.studentQueue.add(s);
                break;


            case 4:
                flag = false;

        }

    }

}catch (Exception e){
    e.printStackTrace();
}
    }
}

//    class SortByAge implements Comparator<Student> {
//
//        @Override
//        public int compare(Student o1,Student o2) {
//
//
//            return o2.getAge()-o1.getAge();
//
//            //descending because o2 is greater than o1
//
//        }
//    }
//}