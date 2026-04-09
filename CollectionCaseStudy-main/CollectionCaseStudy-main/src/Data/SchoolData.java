package Data;

import Entity.Student;
import Entity.Teacher;

import java.io.Serializable;
import java.util.Comparator;
import java.util.concurrent.ConcurrentHashMap;

public class SchoolData {

   public ConcurrentHashMap <Integer, Student> studentData = new ConcurrentHashMap<>();
   public ConcurrentHashMap <Integer, Teacher> teacherData = new ConcurrentHashMap<>();

}



