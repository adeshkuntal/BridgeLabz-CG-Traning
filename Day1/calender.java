
package Day1;

import java.util.*;

public class calender {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String date = sc.next();
        String[] arr = date.split("-");

        int day = Integer.parseInt(arr[0]);
        int month = Integer.parseInt(arr[1]);
        int year = Integer.parseInt(arr[2]);
        
        int days = 31;

        boolean leap = false;
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            leap = true;
        }

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        } else if (month == 2) {
            if (leap) {
                days = 29;
            } else {
                days = 28;
            }
        }

        if(day < days){
            day++;
        }
        else{
            if(day== 31 && month==12){
                day = 1;
                month = 1;
                year++;
            }
            else{
                month++;
                day = 1;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d", day, month, year);

        sc.close();
    }
}
