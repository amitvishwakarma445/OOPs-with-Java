package Unit_4;

import java.util.ArrayList;
import java.util.Collections;

class Students implements Comparable<Students> {
    private int roll_No;
    private String name;
    private String cource;

    Students(int roll_No, String name, String cource){
        this.roll_No = roll_No;
        this.name = name;
        this.cource = cource;
    }
    public String toString(){
        return roll_No +" "+ name +" "+ cource;
    }

    public int compareTo(Students pro) {
        return this.roll_No-pro.roll_No;
    }
}
public class ComparableInterface {
    public static void main(String[] args) {
        ArrayList<Students> arrlist = new ArrayList<>();
        arrlist.add(new Students(22,"ram","b.tech"));
        arrlist.add(new Students(56,"shyam","ca"));
        arrlist.add(new Students(45,"geeta","bsc"));
        arrlist.add(new Students(68,"bhajan","mca"));
        System.out.println(arrlist);
        Collections.sort(arrlist);
        System.out.println(arrlist);

    }
}
