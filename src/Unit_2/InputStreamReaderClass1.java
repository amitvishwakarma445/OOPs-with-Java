package Unit_2;

import java.io.*;

public class InputStreamReaderClass1 {
    public static void main(String[] args) throws  Exception {
        FileInputStream fin = new FileInputStream("D:/bcd.txt");
        Reader rr = new InputStreamReader(fin);
        BufferedReader br = new BufferedReader(rr);

        String s1 = br.readLine();
        String s2 = br.readLine();
        String s3 = br.readLine();
        String s4 = br.readLine();
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        rr.close();
        fin.close();

    }
}
