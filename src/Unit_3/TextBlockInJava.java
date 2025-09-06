package Unit_3;

public class TextBlockInJava {
    public static void main(String[] args) {
        String message = "A-143, 9th Floor, Sovereign Corporate Tower,\n" +
                "Sector-136, Noida,\n" +
                "Uttar Pradesh - 201305";

// BETTER : Using text blocks
// gets rid of lots of the clutter
    String messag = """ 
             A-143, 9th Floor, Sovereign Corporate Tower, 
    Sector-136, Noida, 
    Uttar Pradesh - 201305""";
        System.out.println(messag);
        System.out.println(message);
    }
}
