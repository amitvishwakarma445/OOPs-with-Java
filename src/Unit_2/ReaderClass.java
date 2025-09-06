package Unit_2;
import java.io.*;
public class ReaderClass {
    public static void main(String[] args){
        try {
            FileReader reader = new FileReader("D:/python programming/unit_3_Python/List.py/");
            int data = reader.read();
            while (data != -1) {
                System.out.print((char) data);
                data = reader.read();
            }
            reader.close();
        } catch (IOException ee) {
            System.out.println(ee.getMessage());
        }


    }
}
