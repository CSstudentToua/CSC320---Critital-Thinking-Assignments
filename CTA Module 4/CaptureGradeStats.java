import java.util.Scanner;

public class CaptureGradeStats {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        //Declare Variables
        double grade;
        double total = 0;
        double max = 0;
        double min = 0;
        double avg;

        System.out.println("Grade Statistics Calculator");
        //For loop to iterate 10 grades for a total.
        for(int i = 1; i <= 10; i++){
            System.out.println("Enter grade " + i + ": ");
            grade = keyboard.nextDouble();
            total += grade;
            //Finding the Min, Max of the 10 grades
            if (i == 1){
                max = grade;
                min = grade;
            } else if(grade > max){
                max = grade;
            } else if(grade < min){
                min = grade;
            }

        }
        //Calculate Average
        avg = total / 10;
        //Results
        System.out.println("Average Grade: " + avg);
        System.out.println("Max Grade: " + max);
        System.out.println("Minimum Grade: " + min);
            
        
    }
}
