package PracticeInCollege.OOPs_pillar;

interface Shape1{
    void area();
}

class Rectangle1 implements Shape1{
    int len, bred;
    Rectangle1(int l,  int b){
        len = l;
        bred = b;
    }
    public void area(){
        System.out.println("Area of Rectangle = "+len*bred);
    }
}

class Circle implements Shape1{
    public void area(){
        System.out.println("Area of circle");
    }
}


public class ShapeInterface {
    public static void main(String[] args) {
        Rectangle1 ob = new Rectangle1(3,6);
        ob.area();
    }
}

