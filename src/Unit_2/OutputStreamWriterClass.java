package Unit_2;

import java.io.*;
public class OutputStreamWriterClass {
    public static void main(String[] args) throws Exception{
        FileOutputStream fout = new FileOutputStream("D:/bcd.txt");
        Writer fr = new OutputStreamWriter(fout);
        String s = """
                hello bhai aap kaise hai
                bhai mai to thik hu aap aapna batao 
                aap kaise hai
                """;
        fr.write(s);
        fr.flush();
        System.out.println("successful write.");
    }
}
