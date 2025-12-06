//Jacob Andrew Brown

import java.util.Scanner;

public class ClockTimeDemo {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        boolean repeat = true;

        System.out.println("Convert military time into 12-hour clock time!!!");
        
        while(repeat) {
        	// this try and catch is converting by 3 different variables
            try {
                System.out.print("Enter the hours on the military clock: ");
                int h = key.nextInt();
                System.out.print("Enter the minutes on the military clock: ");
                int m = key.nextInt();
                System.out.print("Enter the seconds on the military clock: ");
                int s = key.nextInt();

                TimeConverter tc1 = new TimeConverter();
                tc1.updateTime(h, m, s);
                System.out.print("12-hour clock time → ");
                tc1.displayTime();
            } catch(TimeException e) {
                // This prints the exception but does NOT stop the program
            	System.out.println(e.getMessage());
            }
            
            //this try and catch converts through a single variable
            try {
                System.out.print("Enter 24 hour clock time in the format “hours:minutes:seconds”: ");
                String timeStr = key.next();
                TimeConverter tc2 = new TimeConverter();
                tc2.updateTime(timeStr);
                System.out.print("12-hour clock time → ");
                tc2.displayTime();
            } catch(TimeException e) {
            	System.out.println(e.getMessage());
            }

            // Ask user if they want to repeat
            System.out.print("Would you like to do this again? Enter “Yes” or “No”: ");
            String ans = key.next();
            if(!ans.equalsIgnoreCase("Yes")) {
                repeat = false;
                System.out.println("Exiting the program!");
            }
        }


        System.exit(0);
    }
}


