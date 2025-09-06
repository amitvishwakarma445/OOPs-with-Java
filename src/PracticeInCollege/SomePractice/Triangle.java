package basics.java;

public class Triangle {

    private int length;
    private int width;

    public Triangle(int l, int w){
        this.length = l;
        this.width = w;
    }

    public Triangle(Triangle x){
        this.length = x.length;
        this.width = x.width;
    }

    public static void main(String[] args) {

    }
}
