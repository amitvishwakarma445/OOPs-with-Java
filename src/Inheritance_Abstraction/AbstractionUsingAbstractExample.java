package Inheritance_Abstraction;

/*
* Class level--> yes possible, if we make class as abstract it can't be instantiated
*                (can't create object of the class but can create reference of that class).
* Method level--> yes possible, if we make method as abstract, we can;t give the body of the method
* Variable level--> No, we can't use abstract at variable level.
*
* Note :- if a class contain at least one abstract method, mark that class as 'abstract' class.
* */

abstract class Plane1{
     abstract void takeOff();
     abstract void fly();
     abstract void land();
}

// 1 child
class PassengerPlane1 extends Plane1{
    public void takeOff() {
        System.out.println("Passenger Plane take off");
    }
    public void fly(){
        System.out.println("Passenger Plane fly");
    }
    public void land(){
        System.out.println("Passenger Plane land");
    }
}

// 2 child
class CargoPlane1 extends Plane1{
    public void takeOff() {
        System.out.println("Cargo Plane take off");
    }
    public void fly(){
        System.out.println("Cargo Plane fly");
    }
    public void land(){
        System.out.println("Cargo Plane land");
    }
}

// 3 child
class FighterPlane1 extends Plane1{
    public void takeOff() {
        System.out.println("Fighter Plane take off");
    }
    public void fly(){
        System.out.println("Fighter Plane fly");
    }
    public void land(){
        System.out.println("Fighter Plane land");
    }
}

class Airport1{
    //----True Polymorphism----//
    public void allowPlane(Plane1 p){  // reference of the abstract class
        p.fly();
        p.takeOff();
        p.land();
        System.out.println();
    }

}
public class AbstractionUsingAbstractExample {
    public static void main(String[] args) {
        Airport1 air = new Airport1();
        air.allowPlane(new PassengerPlane1());
        air.allowPlane(new CargoPlane1());
        air.allowPlane(new FighterPlane1());
    }
}
