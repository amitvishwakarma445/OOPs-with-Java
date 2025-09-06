package PracticeInCollege.SomePractice.java;
import java.util.ArrayList;

class Student{
    private String name;
    private int grade;
    ArrayList<String> course = new ArrayList<>();
    Student(String name, int grade){
        this.name = name;
        this.grade = grade;
    }

    void addCourse(String course){
        this.course.add(course);
    }

    String removeCourse(int idx){
        if(idx > course.size()) return "index out of bound";
        String removedCourse = course.get(idx);
        course.remove(idx);
        return removedCourse;
    }

    void getDetails(){
        System.out.println("Name : "+name);
        System.out.println("Grade : "+grade);
        System.out.print("Course : ");
        System.out.println("Course "+course);
    }
}
public class StudentSummery {

    public static void main(String[] args) {
        Student st1 = new Student("Amit", 10);
        st1.addCourse("DBMS");
        st1.addCourse("OS");
        // get all details of st1
        st1.getDetails();

        System.out.println();

        // remove st1 wrong course
        st1.removeCourse(1);
        // add new course
        st1.addCourse("Web Technology");
        st1.addCourse("COA");
        // get all details of st1
        st1.getDetails();

        System.out.println();

        Student st2 = new Student("Raghav", 9);
        st2.addCourse("Computer network");
        st2.addCourse("Compiler Design");
        // get all details of st2
        st2.getDetails();
    }
}
