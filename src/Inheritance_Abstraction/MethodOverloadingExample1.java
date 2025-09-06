package Inheritance_Abstraction;


class Animal1{}
class Monkey extends Animal1{}

class AnimalApp{
    public void m1(Monkey m){
        System.out.println("Monkey Version");
    }
    public void m1(Animal1 a){
        System.out.println("Animal Version");
    }
}

public class MethodOverloadingExample1 {
    public static void main(String[] args){
        AnimalApp ani = new AnimalApp();

        Monkey monkey = new Monkey();
        Animal1 animal = new Animal1();

        ani.m1(monkey);   // Monkey Version
        ani.m1(animal);   // Animal Version

        // // Now create Child object and assign it to the parent

        Animal1 mon = new Monkey();
        ani.m1(mon);  // Animal Version

    }
}
