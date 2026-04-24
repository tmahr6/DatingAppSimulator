/*
 * Name(s): Tyler Mahr
 * Lab Section: 002
 * CPSC 1061 - Lab 5
 * 2/21/22
*/

 //imports the scanner
 import java.util.Scanner;

public class DatingApp {
    public static void main(String[] args) {
        //creates scanner object
        Scanner scnr = new Scanner(System.in);

        //variables
        String snapUserName1 = "";
        String snapUserName2 = "";
        String mostCompatible = "";
        String firstName = "";
        String lastName = "";
        String name1 = "";
        String name2 = "";
        String favMovie1 = "";
        String favMovie2 = "";
        String favFood1 = "";
        String favFood2 = "";
        String songGenre1 = "";
        String songGenre2 = "";
        int yearBorn1 = 0;
        int yearBorn2 = 0;
        int bdayMonth1 = 0;
        int bdayMonth2 = 0;
        int days = 0;
        int bdayDay1 = 0;
        int bdayDay2 = 0;
        int snapScore1 = 0;
        int snapScore2 = 0;
        int count = 0;
        double compatibilityScore = 0;
        double highestCompScore = 0;


        //first set of data (actual user's data)
        System.out.println("Hello, user, please put in your snapchat username:");
        snapUserName1 = scnr.next();

        //gets name of user
        System.out.println("Put in your first name:");
        firstName = scnr.next();
        System.out.println("Put in your last name:");
        lastName = scnr.next();
        name1 = firstName + lastName;
        System.out.println("Put in the year you were born:");
        yearBorn1 = scnr.nextInt();
        System.out.println("Put in your birthday month as an integer:");
        bdayMonth1 = scnr.nextInt();

        //while loop until user gives proper input
        while(!(bdayMonth1 >= 1 && bdayMonth1 <= 12))
        {
            System.out.println("Invalid birthday month. Please put in a birthday month between 1 and 12:");
            bdayMonth1 = scnr.nextInt();
            scnr.nextLine();
        }

        //gets birthday day
        System.out.println("Put in your birthday day:");
        bdayDay1 = scnr.nextInt();
        scnr.nextLine();

        //calculates days correlating to each month
        if(bdayMonth1 == 4 || bdayMonth1 == 6 || bdayMonth1 == 9 || bdayMonth1 == 11) {
            days = 30;
        }
        else if (bdayMonth1 == 1 || bdayMonth1 == 3 || bdayMonth1 == 5 || bdayMonth1 == 7 || bdayMonth1 == 8 || bdayMonth1 == 10 || bdayMonth1 == 12) {
            days = 31;
        }
        else {
            if(yearBorn1 % 4 == 0 && yearBorn1 % 100 != 0 || yearBorn1 % 400 == 0) {
                days = 29;
            }
            else {
                days = 28;
            }
        }

        //while loop until user gives proper input
        while(!(bdayDay1 >= 1 && bdayDay1 <= days)) {
            System.out.println("Invalid day. Please put in a valid day:");
            bdayDay1 = scnr.nextInt();
            scnr.nextLine();
        }

        //gets other inputs needed to compare
        System.out.println("Put in your favorite food:");
        favFood1 = scnr.nextLine();
        System.out.println("Put in your favorite movie:");
        favMovie1 = scnr.nextLine();
        System.out.println("Put in your favorite song genre:");
        songGenre1 = scnr.nextLine();
        System.out.println("Please put in your snap score:");
        snapScore1 = scnr.nextInt();
        
        //second set of data (another person's data)
        do {
            //asks for snapchat username
            System.out.println("Please put the snapchat username of an account:");
            snapUserName2 = scnr.next();

            //breaks out of loop
            if(snapUserName2.equals("~801~")) {
                break;
            }

            //gets name of person
            System.out.println("Put in their first name:");
            firstName = scnr.next();
            System.out.println("Put in their last name:");
            lastName = scnr.next();
            name2 = firstName + lastName;

            //gets birthday year and month
            System.out.println("Put in the year they were born:");
            yearBorn2 = scnr.nextInt();
            System.out.println("Put in their birthday month as an integer:");
            bdayMonth2 = scnr.nextInt();

            //while loop until user gives proper input
            while(!(bdayMonth2 >= 1 && bdayMonth2 <= 12))
            {
                System.out.println("Invalid birthday month. Please put in a birthday month between 1 and 12:");
                bdayMonth2 = scnr.nextInt();
                scnr.nextLine();
            }

            //gets birthday day
            System.out.println("Put in their birthday day:");
            bdayDay2 = scnr.nextInt();
            scnr.nextLine();

            //calculates days correlating to each month
            if(bdayMonth2 == 4 || bdayMonth2 == 6 || bdayMonth2 == 9 || bdayMonth2 == 11) {
                days = 30;
            }
            else if (bdayMonth2 == 1 || bdayMonth2 == 3 || bdayMonth2 == 5 || bdayMonth2 == 7 || bdayMonth2 == 8 || bdayMonth2 == 10 || bdayMonth2 == 12) {
                days = 31;
            }
            else {
                if(yearBorn2 % 4 == 0 && yearBorn2 % 100 != 0 || yearBorn2 % 400 == 0) {
                    days = 29;
                }
                else {
                    days = 28;
                }
            }

            //while loop until user gives proper input
            while(!(bdayDay2 >= 1 && bdayDay2 <= days)) {
                System.out.println("Invalid day. Please put in a valid day:");
                bdayDay2 = scnr.nextInt();
                scnr.nextLine();
            }

            //gets the other inputs needed to compare
            //favorite food
            System.out.println("Put in their favorite food:");
            favFood2 = scnr.nextLine();
            //favorite movie
            System.out.println("Put in their favorite movie:");
            favMovie2 = scnr.nextLine();
            //favorite song genre
            System.out.println("Put in their favorite song genre:");
            songGenre2 = scnr.nextLine();
            //gets snap score
            System.out.println("Please put in their snap score:");
            snapScore2 = scnr.nextInt();

            //Calculations for compatibility
            //compares the user's(name1) and matchee's(name2) name
            //for loop iterating name1 letters
            for(int i = 0; i < name1.length(); i++) { 
                //for loop iterating name2 letters      
                for(int x = 0; x < name2.length(); x++) { 
                    //compares letters to see if match
                    if((name1.charAt(i)) == (name2.charAt(x))) { 
                        count = count + 1;
                        break;
                    }
                }
            } 
            compatibilityScore = (double)count / name1.length();
     
            //compares the user's bday year and matchee's bday year
            int subtractYears = yearBorn1 - yearBorn2;
            if(Math.abs(subtractYears) <= 3 && Math.abs(subtractYears) >= -3)
            {
                compatibilityScore = compatibilityScore * 1.01;
            }

            //compares the user's and matchee's birthday months
            if((bdayMonth1 - bdayMonth2) <= 2 && (bdayMonth1 - bdayMonth2) >= - 2)
            {
                compatibilityScore = compatibilityScore * 1.03;
            }

            //compares the user's and matchee's birthday days
            if((bdayDay1 - bdayDay2) <= 10 && (bdayDay1 - bdayDay2) >= -10)
            {
                compatibilityScore = compatibilityScore * 1.01;
            }

            //compares user's and matchee's favorite foods
            if(favFood1.equalsIgnoreCase(favFood2))
            {
                compatibilityScore = compatibilityScore * 1.02;
            }

            //compares user's and matchee's favorite movie
            if(favMovie1.equalsIgnoreCase(favMovie2))
            {
                compatibilityScore = compatibilityScore * 1.03;
            }

            //compares the user's and matchee's favorite song genre
            if(songGenre1.equalsIgnoreCase(songGenre2))
            {
                compatibilityScore = compatibilityScore * 1.04;
            }

            //checks snap score for bot and skips the iteration
            if(snapScore2 == 0)
            {
                System.out.println("Bot has been detected. Do not consider dating this user.");
                compatibilityScore = 0;
                snapUserName2 = "";
                name2 = "";
                favMovie2 = "";
                favFood2 = "";
                songGenre2 = "";
                bdayMonth2 = 0;
                yearBorn2 = 0;
                bdayDay2 = 0;
                count = 0;
                continue;
            }

            //stores compatibility if highest compatible
            if(highestCompScore < (compatibilityScore * 100))
            {
                highestCompScore = compatibilityScore * 100;
                mostCompatible = snapUserName2;
            }

            //initializes varaibles at end of loop
            compatibilityScore = 0;
            snapUserName2 = "";
            name2 = "";
            favMovie2 = "";
            favFood2 = "";
            songGenre2 = "";
            bdayMonth2 = 0;
            yearBorn2 = 0;
            bdayDay2 = 0;
            count = 0;

        } while(!(snapUserName2.equals("~801~")));
        
        //Add a print statement in the form of 
        //"Your closest match is (closest match snapchat username) with a compatibility rating of (best compatibility)%."\
        System.out.print("Your closest match is " + mostCompatible + " with a compatibility rating of ");
        System.out.printf("%.2f", highestCompScore);
        System.out.println("%.");
        
    }
}
