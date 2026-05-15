import java.util.ArrayList;
import java.util.HashMap;

abstract class Person {
    String name;
    int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public abstract void displayInfo();
}

class Student extends Person {
    ArrayList<String> enrolledCourses;

    public Student(String name, int id) {
        super(name, id);
        this.enrolledCourses = new ArrayList<>();
    }

    public void CreateCourse(String courseName) {
        enrolledCourses.add(courseName);
    }

    @Override
    public void displayInfo() {
        System.out.println("Student: " + name);
        System.out.println("ID: " + id);
        System.out.println("Courses: " + enrolledCourses);
    }
}

class Lecturer extends Person {
    ArrayList<String> teachingCourses;

    public Lecturer(String name, int id) {
        super(name, id);
        this.teachingCourses = new ArrayList<>();
    }

    public void CreateCourse(String courseName) {
        teachingCourses.add(courseName);
    }

    @Override
    public void displayInfo() {
        System.out.println("Lecturer: " + name);
        System.out.println("ID: " + id);
        System.out.println("Teaching: " + teachingCourses);
    

    }
}

class Course {
    String courseName;
    Lecturer lecturer;
    ArrayList<Student> students;

    public Course(String courseName, Lecturer lecturer) {
        this.courseName = courseName;
        this.lecturer = lecturer;
        this.students = new ArrayList<>();
        lecturer.CreateCourse(courseName);
    }

    public void addStudent(Student student) {
        students.add(student);
        student.CreateCourse(courseName);
    }

    public void displayInfo() {
        System.out.println("Course: " + courseName);
        System.out.println("Lecturer: " + lecturer.name);
        System.out.println("Students:");
        for (Student s : students) {
            System.out.println(s.name);
        }
    }
}

public class SaveData {

    HashMap<Integer, Student> studentsMap;
    HashMap<String, Course> coursesMap;

    public SaveData() {
        studentsMap = new HashMap<>();
        coursesMap = new HashMap<>();
    }

    public void addStudent(Student student) {
        studentsMap.put(student.id, student);
    }

    public void addLecturer(Lecturer lecturer) {
        System.out.println("Lecturer added: " + lecturer.name);
    }
    public void CreateCourse(Course course) {
        coursesMap.put(course.courseName, course);
    }

    public void enrollStudentInCourse(int studentId, String courseName) {
        Student student = studentsMap.get(studentId);
        Course course = coursesMap.get(courseName);
        if (student != null && course != null) {
            course.addStudent(student);
        }
    }

    public void printAllCourses() {
        for (Course course : coursesMap.values()) {
            course.displayInfo();
        }
    }




 
    public static void main(String[] args) {
        SaveData Data = new SaveData();

        Student student1 = new Student("Nika Cherkezishvili", 213252);
        Student student2 = new Student("Jony Megreli", 532526);
        Student student3 = new Student("Gocha Tsurtsumia", 3534534);

        Lecturer lecturer1 = new Lecturer("Sergo Kvizhinadze", 101125);
        Lecturer lecturer2 = new Lecturer("Anastasia Maisuradze", 924336);

        Data.addStudent(student1);
        Data.addStudent(student2);
        Data.addStudent(student3);

        Data.addLecturer(lecturer1);
        Data.addLecturer(lecturer2);

        Course course1 = new Course("Python", lecturer1);
        Course course2 = new Course("Java", lecturer2);

        Data.CreateCourse(course1);
        Data.CreateCourse(course2);

        Data.enrollStudentInCourse(213252, "Python");
        Data.enrollStudentInCourse(213252, "Java");
        Data.enrollStudentInCourse(532526, "Python");
        Data.enrollStudentInCourse(532526, "Java");
        Data.enrollStudentInCourse(3534534, "Python");

        System.out.println("Courses Info");
        Data.printAllCourses();




    }
}