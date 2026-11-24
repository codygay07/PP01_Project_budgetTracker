import java.util.Scanner;

public class budgetTracker {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        Budget budget = new Budget();
        int choice =-1;
        while(choice !=0){
            System.out.println("\n~~~~ BUDGET TRACKER ~~~~");
            System.out.println("1. Set income");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = input.nextInt();
            if(choice == 1){
                System.out.print("Income: ");
                double income = input.nextDouble();
                budget.setIncome(income);
                System.out.println("Income set to " +budget.getIncome());
            } else if(choice != 0){
                System.out.println("Invalid choice.");
            }
        }
    }
}