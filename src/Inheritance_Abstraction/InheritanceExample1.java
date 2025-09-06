package Inheritance_Abstraction;

// BaseClass or SuperClass or ParentClass

class Person{
    public String name;
    public String address;
    public int age;
}

// DerivedClass or SubClass or ChildClass

class Student extends Person{
    public int marks;
    public String grade;


    // constructure
    Student(String name, String address, int age, int marks, String grade){
        this.name = name;
        this.address = address;
        this.age = age;
        this.marks = marks;
        this.grade = grade;


    }
    public void display(){
        System.out.println("Name is   :: "+name);
        System.out.println("Address is:: "+address);
        System.out.println("Age is    :: "+age);
        System.out.println("Marks is  :: "+marks);
        System.out.println("grade is  :: "+grade);
    }
}

public class InheritanceExample1 {
    public  static void main(String[] args){

        Student ram = new Student("Ram", "Lucknow", 22, 98, "A");
        ram.display();
    }
}
