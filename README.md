# Monthly Budget Tracker

## Project Description

My Monthly Budget Tracker is a Java program that helps you keep track of monthly income and expenses. Users can enter their income, add expenses, organize expenses into different categories, and see how much money they have left. The program also allows users to set a spending limit and check if they have went over it.

I created this project to practice the programming concepts that I learned in Programming Principles I and get more experience working with the concepts.

## How to Run the Program

1. Download the GitHub Repo.
2. Open the project in Eclipse.
3. Make sure all 3 Java files are in the same project:
   - budgetTracker.java
   - Budget.java
   - Expense.java
4. Run budgetTracker code.
## Features and Functionality
- **Set Income:** Lets you enter your monthly income.
- **Add Expense:** Lets you enter a name, amount of expense, and the category of the expense.
- **View Expenses:** Lets you see all expenses that have been entered in.
- **Spending Summary:** Lets you see how much money has been spent from each category.
- **Set Spending Limit:** Lets you set a limit for how much you want to spend.
- **View Balance:** Lets you see your income, total expenses, and remaining balance.
- **Spending Limit Warning:** The program will tell you if you go over your spending limit.

The expense categories is an array of: Housing, Utilities, Groceries, Transportation, Entertainment, Personal, and Other.

## Programming Concepts Used

### 1. Java Fundamentals (Chapters 1–6)

- **Variables, Data Types, and Expressions:** I used int, double, and String variables to store choices, income, expenses, and categories.
- **Conditional Statements:** I used if, else if, and else statements to control the menu choices and check spending limits.
- **Loops:** I used while loops to keep the menu running and for loops to go through the expenses and categories.
- **Methods :** Created methods like addExpense(), viewExpenses(), total(), and categoryTotal() to organize the program and do different tasks. These methods helped keep fewer lines of total code.

### 2. Strings, Characters, and Math (Chapter 4)

- **Strings:** Used Strings to store expense names and categories and compare categories using .equals().
- **Math:** Used addition and subtraction to calculate total expenses and remaining balances.
- **Printing Numbers:** Used printf() to display money amounts with two decimal places.

### 3. Arrays and Data Organization (Chapters 7–8)

- **1-D Arrays:** Used an array of Strings to store expense categories.
- **Arrays of Objects:** Used an array of 100 total Expense objects to store the user's expenses.
- **Iterating Arrays:** Used loops to go through arrays to calculate spending totals and display the expenses.

### 4. Objects and Classes (Chapter 9)

- **Custom Classes:** Created three classes: budgetTracker, Budget, and Expense.
- **Different Classes Jobs:** Each class has its own job. The budgetTracker class handles the menu and users inputs, the Budget class handles incomes and expenses, and the Expense class stores information about each purchase.
- **Encapsulation:** Used private variables and public methods to control access to information and variables.
- **Objects:** Created Expense objects and stored them in the Budget class's array to keep track of all purchases.

## My Reflection

One of the biggest things I learned from this project was how to use classes and objects together instead of putting everything into one class. I also got more comfortable working with arrays involving objects, methods, and encapsulation.
I learned how each class can have its own responsibilities and how they can work together to make the program function correctly. This helped me understand how to organize code and make it manageable.

One challenge I had was using objects/classes to work correctly. I had some practice from the Labs, but this project pushed me to test these skills in different classes and have them interact with each other. Another challenge was learning how to connect Eclipse to GitHub and committing my code to save my progress. At first, I had to figure out how all the different parts would work together, but after practicing, I became more comfortable using GitHub.

This project helped me understand how these concepts will help me get better at coding for the future. Additionally, this project helped me learn how to edit a README.md file to learn the tricks for:

 **BOLD,**
#  DIFFERENT
## SIZED 
### FONTS,
- BULLETS,
  - BULLETS,
### and
1. Numbered Lists
2.
3.
---
Learning how to use these formatting options will help me make future projects easier to read and understand. It also helped me show my code so other people can understand how my program works.

If I had more time, I would add the ability to edit and delete expenses, easier to read menu, and also add a budgeting goal feature in the code. I think these features would make the program more useful and give users more features to use when budgeting. I would also like to improve the overall layout of the program to make it easier for the users that may not be as technical.

Overall, this project gave me more practice with Java and helped me understand how code a useful program. It also helped me be more confident in using what we learned in class and applying them to a larger project. I feel like I have a better understanding of how to build a program using the PP01 concepts and how to improve my coding skills.
