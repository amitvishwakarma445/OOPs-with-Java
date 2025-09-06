package Unit_4;

import java.util.*;
record Student(int id, String name, int age){}
class idCompare implements Comparator<Student>{
    @Override
    public int compare(Student s1, Student s2) {
        return s1.id()-s2.id();
    }
}
class ageCompare implements Comparator<Student>{
    @Override
    public int compare(Student s1, Student s2) {
        return s1.age()-s2.age();
    }
}
class nameCompare implements Comparator<Student>{
    @Override
    public int compare(Student s1, Student s2) {
        return s1.name().compareTo(s2.name());
    }
}
class comparatorEx{
    public static void main(String[] args) {
        Student s1 = new Student(45,"harshit", 23);
        Student s2 = new Student(34,"rakesh", 21);
        Student s3 = new Student(55,"rabish",22);
        TreeMap<Student, String> map = new TreeMap<>(new idCompare());
        map.put(s1,"b.tech");
        map.put(s2, "mca");
        map.put(s3,"b.ca");
        for (Map.Entry<Student,String> x : map.entrySet()){
            Student s = x.getKey();
            String str = x.getValue();
            System.out.println(s+" "+str);
        }
        System.out.println();

        TreeMap<Student, String> map1 = new TreeMap<>(new ageCompare());
        map1.put(s1,"b.tech");
        map1.put(s2, "mca");
        map1.put(s3,"b.ca");
        for (Map.Entry<Student,String> x : map1.entrySet()){
            Student s = x.getKey();
            String str = x.getValue();
            System.out.println(s+" "+str);
        }
        System.out.println();
        TreeMap<Student, String> map2 = new TreeMap<>(new nameCompare());
        map2.put(s1,"b.tech");
        map2.put(s2, "mca");
        map2.put(s3,"b.ca");
        for (Map.Entry<Student,String> x : map2.entrySet()){
            Student s = x.getKey();
            String str = x.getValue();
            System.out.println(s+" "+str);
        }
    }

}
