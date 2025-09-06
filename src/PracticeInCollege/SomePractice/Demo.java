package basics.java;

public class Demo {
    int a = 10;
    int b = 10;

    public static void main(String[] args) {
        int c = 5;
        int d = 5;

        Demo demo = new Demo();

        System.out.println(c==d);
        System.out.println(demo.a==demo.b);


    }
}

