package PracticeInCollege.OOPs_pillar;

class Shape{
    void getArea(int x, int y){
        System.out.println("Area of shape calculated : "+(x*y));
    }
    void getVolume(){
        System.out.println("Volume of shape calculated");
    }
}
class Rectangle extends Shape{
    void getArea(int x, int y){
        System.out.println("area of rectangle = "+(x*y));
        super.getVolume();
        super.getArea(3,6);
    }
}

class Main{
    public static void main(String[] args){
        Rectangle rect = new Rectangle();
        rect.getArea(1,4);
    }
}