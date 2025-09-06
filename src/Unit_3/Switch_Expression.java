package Unit_3;

import java.sql.SQLOutput;

public class Switch_Expression {
    public static void main(String[] args) {
        enum Day { SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY; }

        //int numLetters = 0;
        Day day = Day.SATURDAY;
        System.out.println(switch (day) {
            case MONDAY,TUESDAY,WEDNESDAY -> 3;
            case THURSDAY,FRIDAY,SATURDAY -> 5;
            case SUNDAY -> 6;
            default -> throw new IllegalStateException("yah day uplabdh nahi hai");
        });


    }
}
