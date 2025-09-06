package basics.java;

public class StringException {
    public static void main(String[] args) {
        try{
            String s= "abc";
            int i = Integer.parseInt(s);

            //System.out.println(s.length());
        }
        catch(Exception saumya){

            System.out.println(saumya);
        }
    }
}
