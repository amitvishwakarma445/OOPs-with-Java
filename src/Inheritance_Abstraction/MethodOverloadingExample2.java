package Inheritance_Abstraction;


class Calculator1{
    public void add(int a, int b){
        System.out.println("sum of given two integer numbers = "+(a+b));
    }

    public void add(double a, double b){
        System.out.println("sum of given two double numbers = "+(a+b));
    }

    public void add(float a, float b){
        System.out.println("sum of given two float numbers = "+(a+b));
    }

}
public class MethodOverloadingExample2 {
    public static void main(String[] args) {
        Calculator1 c = new Calculator1();

        c.add(2,5);       // exact match---> (int, int)
        c.add(2.5f, 2.5f);// exact match---> (float, float)
        c.add(2.5, 2.5);  // exact match----> (double, double)

        c.add('A', 'A');  // by default type Promotion(char->int)----> (int, int)
        c.add(4L,5L);     // by default type Promotion(Long->float)----> (float, float)
    }
}
