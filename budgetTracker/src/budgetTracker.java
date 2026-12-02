import java.util.Scanner;

public class budgetTracker {

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        Budget budget = new Budget();
        String[] categories={"Housing","Utilities" ,"Groceries","Transportation","Entertainment","Personal","Other"};
        int choice =-1;
        while(choice !=0){
            System.out.println("\n~~~~ BUDGET TRACKER ~~~~");
            System.out.println("1. Set income");
            System.out.println("2. Add expense");
            System.out.println("3. View expenses");
            System.out.println("4. Spending summary");
            System.out.println("5. Set spending limit");
            System.out.println("6. View balance");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = input.nextInt();
            if (choice == 1) {
                System.out.print("Income: ");
                double income =input.nextDouble();
                budget.setIncome(income);
                System.out.println("Income set to " +budget.getIncome());
            }
            else if(choice == 2){
                addExpense(budget,categories);
            }
            else if(choice ==3){
                viewExpenses(budget);
            }
            else if(choice== 4){
                viewSummary(budget,categories);
            }
            else if(choice == 5){
                System.out.print("Spending limit: ");
                double limit =input.nextDouble();
                budget.setSpendingLimit(limit);
                System.out.println("Spending limit set to "+budget.getSpendingLimit());
            }
            else if(choice==6){
                viewBalance(budget);
            }
            else if(choice!=0){
                System.out.println("Invalid choice");
            }
        }
    }
    public static void addExpense(Budget budget, String[] categories){
    	Scanner input = new Scanner(System.in);
        System.out.print("Name of Expense1: ");
        String name =input.nextLine();
        System.out.print("Amount: ");
        double amount =input.nextDouble();
        for(int i =0; i<categories.length;i++){
            System.out.println((i + 1) + ". " +categories[i]);;
        }
        System.out.print("Category: ");
        int number =input.nextInt();
        while(number<1 || number>categories.length){
            System.out.print("Pick 1-7: ");
            number =input.nextInt();
        }
        String category =categories[number - 1];
        if(budget.add(name,amount,category)) {
            System.out.println("Expense added");
        }
        else{
            System.out.println("List is full");
        }
    }
    public static void viewExpenses(Budget budget){
        if(budget.getExpenseCount() ==0){
            System.out.println("No expenses");
        }
        for(int i =0; i<budget.getExpenseCount();i++){
            Expense expense =budget.getExpense(i);
            System.out.printf("%d. %s - $%.2f (%s)\n",i + 1,expense.getName(),expense.getAmount(),expense.getCategory());
        }
    }
    public static void viewSummary(Budget budget,String[] categories){
        System.out.println("\nSpending by category:");
        for(int i= 0; i <categories.length;i++){
            double total =budget.categoryTotal(categories[i]);
            System.out.printf("%s: %.2f\n",categories[i],total);
        }
    }
    public static void viewBalance(Budget budget){
        System.out.printf("Income: %.2f\n",budget.getIncome());;
        System.out.printf("Expenses:  %.2f\n",budget.total());
        System.out.printf("Remaining: %.2f\n",budget.balance());
        if(budget.getSpendingLimit()>0){
            if(budget.total()>budget.getSpendingLimit()){
                System.out.println("You are over spending limit.");
            }
        else{
                System.out.println("You are within spending limit.");
            }
        }
    }
}