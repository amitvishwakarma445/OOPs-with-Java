package Unit_3;
record Employee(String Name, int Salary){
    static String Company = "google";
}
public class Record {
    public static void main(String[] args) {
        System.out.println(Employee.Company);
        Employee e = new Employee("hari prasad", 120000);
        System.out.println(e.Name());
        System.out.println(e.Salary());
        System.out.println(e);
        System.out.println(e.Company);
    }
}
