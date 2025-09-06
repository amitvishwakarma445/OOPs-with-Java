package Unit_2;
import java.io.*;
public class InputStreamReaderClass {
    public static void main(String[] args) throws Exception {
        InputStreamReader r = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(r);
        System.out.println("enter 4 line data :-");
        String name1 = br.readLine();
        String name2 = br.readLine();
        String name3 = br.readLine();
        String name4 = br.readLine();

        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name3);
        System.out.println(name4);

    }
}

