package Unit_2;
import java.io.*;
public class WriterClass {
    public static void main(String[] args) {
        try{
            Writer wr = new FileWriter("D:/bbc.txt");
            String s = "I love suman to much";
            wr.write(s);
            wr.close();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
