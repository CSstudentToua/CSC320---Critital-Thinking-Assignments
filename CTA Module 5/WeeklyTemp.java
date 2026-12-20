import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemp {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        //Declare ArrayLists
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temps = new ArrayList<>();


        //Add average daily temperatures to temps ArrayList
        temps.add(31.5);
        temps.add(28.0);
        temps.add(30.5);
        temps.add(32.0);
        temps.add(27.5);
        temps.add(24.0);
        temps.add(35.0);

        //Add days of the week to days ArrayList
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        //Variable declaration
        String input;
        double total = 0;
        double weeklyAvg;
        boolean found = false;

        //User input
        System.out.println("----- Weekly Temperature Program in Degrees Fahrenheit -----");
        System.out.print("Please enter a day of the week or \"week\": ");
        input = keyboard.nextLine();

        //Display weekly temperatures and average
        if (input.equalsIgnoreCase("week")) {

            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temps.get(i) + " Degrees Fahrenheit");
                total += temps.get(i);
            }

            weeklyAvg = total / temps.size();

            System.out.printf("Weekly Average: %.2f Degrees Fahrenheit%n", weeklyAvg);

        } else {

            //Search for the requested day
            for (int i = 0; i < days.size(); i++) {

                if (input.equalsIgnoreCase(days.get(i))) {
                    System.out.println(days.get(i) + ": " + temps.get(i) + " Degrees Fahrenheit");
                    found = true;
                    break;
                }
            }

            //Check for invalid input
            if (!found) {
                System.out.println("Invalid input. Please either a weekday or \"week\"");
            }
        }
    }
}