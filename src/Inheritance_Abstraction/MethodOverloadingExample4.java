package Inheritance_Abstraction;


class Calculator3{
    // method Overloading---> same argument type but different number of arguments
    public void add(int a, int b){
        System.out.println("sum of 2 numbers "+(a+b));
    }
    public void add(int a, int b, int c){
        System.out.println("sum of 3 numbers "+(a+b+c));
    }
    public void add(int a, int b, int c, int d) {
        System.out.println("sum of 4 numbers " + (a + b + c + d));
    }
}


class AdvancedCalculator{
    // var... argument----> 0 to n arguments
    public void add(int... args){
        int sum=0;
        for(int num : args) sum += num;
        System.out.println("Sum is :: "+sum);
    }
}


public class MethodOverloadingExample4 {
    public static void main(String[] args) {
        Calculator3 c = new Calculator3();
        c.add(2,4);
        c.add(2,4,6);
        c.add(2,4,6,8);

        AdvancedCalculator ac = new AdvancedCalculator();
        ac.add();
        ac.add(4);
        ac.add(2,4);
        ac.add(2,4,6);
        ac.add(2,4,6,8);
        ac.add(1,2,3,4,5,6,7);
    }
}
