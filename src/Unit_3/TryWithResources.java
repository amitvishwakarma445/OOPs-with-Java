package Unit_3;

import java.io.BufferedReader;
import java.io.FileReader;

public class TryWithResources {
    public static void main(String[] args) {
        try(BufferedReader bfr = new BufferedReader(new FileReader("D:/bcd.txt"))){
            while (true){
                String str = bfr.readLine();
                if(str == null){
                    break;
                }
                System.out.println(str);
            }
        }catch (Exception ee){
            System.out.println(ee.getMessage());
        }
    }
}
