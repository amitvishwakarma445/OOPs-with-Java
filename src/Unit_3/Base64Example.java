package Unit_3;

import java.util.Base64;

public class Base64Example {
    public static void main(String[] args) {
        String str = "amit suman";
        byte[] b = str.getBytes();
        String str1 = Base64.getEncoder().encodeToString(b);
        byte[] brr = Base64.getDecoder().decode(str1);
        String s = new String(brr);
        System.out.println(s);
    }

}
