import java.util.Scanner;

public class AvgWithholding {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        
        //Variable Declaration
        double weeklyIncome;
        double taxRate;
        double taxWithholding;

        System.out.println("Please Enter your weekly income: ");
        weeklyIncome = keyboard.nextDouble();

        //Ladder If-else Statement for different taxRates
        if (weeklyIncome < 500){
            taxRate = .10;
        }else if (weeklyIncome >= 500 && weeklyIncome < 1500) {
            taxRate = .15;
        } else if (weeklyIncome >= 1500 && weeklyIncome < 2500){
            taxRate = .20;
        } else {
            taxRate = .30;
        }

        //Taxwitholding Equation
        taxWithholding = weeklyIncome * taxRate;

        //Results
        System.out.println("Weekly Income: $" + weeklyIncome);
        System.out.println("Tax Rate: " + taxRate * 100 + "%");
        System.out.println("Weekly Tax withholding: $" + taxWithholding);

    }
    
}