package Inheritance_Abstraction;


class  Calculator2{

    public void add(int a, float b){
        System.out.println("int, float");
    }

    public void add(float a, int b){
        System.out.println("float, int");
    }
}


public class MethodOverloadingExample3 {
    public static void main(String[] args){

        Calculator2 c = new Calculator2();

        // c.add(3, 5);  // Compilation Error(CE)--->ambiguous method

    }
}
