public class Q10 {
    public static void main(String[] args) {
        int day = 1000;
        System.out.println("Number Of Years in "+day);
        
        int year = day/365;
        System.out.println("Number of Years are:-"+year);
        
        int month = day%365;
        System.out.println("Number of Moths in:- "+month);
        
        int months = month / 30;
        System.out.println("Number of Months are:-"+months);

        int week = month % 30;
        System.out.println("Number of Weeks in:-"+week);
        
        int weeks = week / 7;
        System.out.println("Number of Weeks are:-"+weeks);

        int days = weeks% 7;
        System.out.println("Number of Days in:-"+days);

    }
}
