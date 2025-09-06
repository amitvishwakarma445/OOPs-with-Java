package Inheritance_Abstraction;


class Animal2{
    String name = "Animal";

    // constructor
    Animal2(){
        System.out.println("Animal constructor is called");
    }

    public void display(){
        System.out.println("Animal");
    }
}

class Dog extends Animal2{
    String name = "Dog";

    // constructor
    Dog(){
        super();  // super()--> called only parent class constructor
        System.out.println("Dog constructor is called");
    }

    public void display(){
        super.display();  // super ---> calls variable and methods of parent class
        System.out.println("Dog");
    }
}
public class InheritanceExample2 {
    public static void main(String[] args) {

        Dog dog = new Dog(); // Animal2 and Dog both constructor will be called

        dog.display();
    }
}
