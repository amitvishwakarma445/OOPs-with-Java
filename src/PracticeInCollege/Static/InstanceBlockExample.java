package PracticeInCollege.Static;

class InstanceBlock{
    // Instance block
    {
        System.out.println("Instance Block Executed");
    }

    // Constructor
    InstanceBlock(){
        System.out.println("Constructor Executed");
    }

}

public class InstanceBlockExample {
    public static void main(String[] args) {
        new InstanceBlock();
        new InstanceBlock();
    }
}
