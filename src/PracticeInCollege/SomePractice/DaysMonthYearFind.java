package PracticeInCollege.SomePractice.java;

public class DaysMonthYearFind {
    public static void main(String[] args) {
        int days = 1329;
        int years = days/365;

        int remaining_day = days%365;

        int weeks = remaining_day/7;
        int day = remaining_day%7;

        System.out.println("Years : "+ years);
        System.out.println("weeks : "+ weeks);
        System.out.println("day : "+ day);

    }
}