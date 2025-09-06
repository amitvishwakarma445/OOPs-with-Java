package Inheritance_Abstraction;

/*
* We can make constructor in abstract class
*
* 1-problem :: Since object is not created for abstract class then how constructor will be used???
* Solution :: using super() keyword in child's constructor
*
* 2-problem :: why we need constructor in abstract class wile we can't create the object of abstract class
* Solution :: To get the property of parent class to child class, we need constructor.
*
* */

abstract class Person1{
    String name;
    int age;
    float height;

    // constructor
    Person1(String name, int age, float height){
        this.name = name;
        this.age = age;
        this.height = height;
    }
}

class Student1 extends Person1{
    int marks;
    float average;

    Student1(String name, int age, float height, int marks, float average){
        super(name, age, height);  // used constructor by super class
        this.marks = marks;
        this.average = average;
    }

    void display(){
        System.out.println("Name is    :: "+name);
        System.out.println("Age is     :: "+age);
        System.out.println("Height is  :: "+height);
        System.out.println("Marks is   :: "+marks);
        System.out.println("Average is :: "+average);
    }


}
public class ConstructorOfAbstractClass {
    public static void main(String[] args) {
        Student1 st = new Student1("Amit", 23, 173.2f, 92, 90.0f);
        st.display();
    }
}
