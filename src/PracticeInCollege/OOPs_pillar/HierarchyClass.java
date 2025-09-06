package PracticeInCollege.OOPs_pillar;

class Vehicle1{
    String model;
    int year;
    String fuelType;
    void fuelEfficiency(){}
    void distanceTravel(){}
    void maxSpeed(){}
}
// sub class1
class Truck extends Vehicle1{
    public Truck(String model, int year, String fuelType){
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }
    void fuelEfficiency(){
        System.out.println("Fuel Efficiency of Truck");
    }
    void distanceTravel(){
        System.out.println("Distanced Traveled by of Truck");
    }
    void maxSpeed(){
        System.out.println("max speed by of Truck is up to 120 kmph");
    }

}

public class HierarchyClass {
    public static void main(String[] args) {

    }
}
