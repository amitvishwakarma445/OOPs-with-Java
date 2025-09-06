import java.util.TreeSet;

class Products implements Comparable<Products>{
   private int pcode;
   private String name;
   private int price;
   Products(int pcode, String name, int price){
       this.pcode = pcode;
       this.name = name;
       this.price = price;
   }
   @Override
   public String toString(){
       return pcode+" "+name+" "+price;
   }
   @Override
   public int compareTo(Products p){
      if(price>p.price) return 1;
      else if(price == p.price) return 0;
      else return -1;

   }
}

public class comparableClass {
    public static void main(String[] args ){
        Products p1 = new Products(6, "Mouse", 150);
        Products p2 = new Products(4, "Monitor", 10000);
        Products p3 = new Products(2, "keyword", 250);
        Products p4 = new Products(9, "Computer", 38000);
        Products p5 = new Products(3, "RAM", 8000);
        TreeSet<Products> ts = new TreeSet<>();
        ts.add(p1);
        ts.add(p2);
        ts.add(p3);
        ts.add(p4);
        ts.add(p5);
        for (Products p : ts) System.out.println(p);

    }

}
