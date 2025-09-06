package Inheritance_Abstraction;

// parent class
class Plane{
    public void takeOff() {
        System.out.println("Plane take off");
    }
    public void fly(){
        System.out.println("Plane fly");
    }
    public void land(){
        System.out.println("Plane land");
    }
}

// 1 child
class PassengerPlane extends Plane{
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
class CargoPlane extends Plane{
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
class FighterPlane extends Plane{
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

class Airport{
    //----True Polymorphism----//
    public void allowPlane(Plane p){
        p.fly();
        p.takeOff();
        p.land();
        System.out.println();
    }

}

public class MethodOverridingExample1 {
    public static void main(String[] args) {
        // for  passenger plane
        PassengerPlane p = new PassengerPlane();
        // for Cargo Plane
        CargoPlane c = new CargoPlane();
        // for Fighter plane
        FighterPlane f = new FighterPlane();

        Airport airport = new Airport();
        airport.allowPlane(p);
        airport.allowPlane(c);
        airport.allowPlane(f);

    }
}
