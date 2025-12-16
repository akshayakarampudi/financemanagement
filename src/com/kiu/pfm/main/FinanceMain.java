 package com.kiu.pfm.main;

import java.util.Scanner;
import com.klu.pfm.service.FinanceService;
import com.klu.pfm.model.Income;
import com.klu.pfm.model.Expense;
import com.klu.pfm.report.MonthlyReport;
import com.klu.pfm.report.MonthlyReportBuilder;
import com.klu.pfm.util.CurrencyValidator;
import com.klu.pfm.util.DateUtil;
import com.klu.pfm.model.Category;
import com.klu.pfm.exception.OverBudgetException;

import java.time.LocalDate;
import java.util.Map;

public class FinanceMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FinanceService service = new FinanceService();

        //  sample transactions
        service.loadFromCSV("C:\\Users\\a\\eclipse-workspace\\OOP JAVA DAY-1\\OOP JAVA DAY-1\\java\\PersonalFinanceManager\\transactions.csv");
        while (true) {
            System.out.println("\n===== PERSONAL FINANCE MANAGER =====");
            System.out.println("1. Add Transaction");
            System.out.println("2. View All Transactions");
            System.out.println("3. Search by Category");
            System.out.println("4. Generate Monthly Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter type (Income/Expense): ");
                        String type = sc.nextLine().trim();

                        System.out.print("Enter ID: ");
                        String id = sc.nextLine().trim();

                        // ID validation
                        if (!id.matches("[IE][0-9]+")) {
                            throw new Exception("Invalid ID! ID must start with I or E followed by numbers (Example: I01, E02)");
                        }


                        System.out.print("Enter date (yyyy-MM-dd): ");
                        String date = sc.nextLine().trim();
                        DateUtil.validate(date);

                        System.out.print("Enter amount: ");
                        double amount = CurrencyValidator.parseAndValidate(sc.nextLine());

                        System.out.print("Enter category: ");
                        String category = sc.nextLine().trim();

                        if (type.equalsIgnoreCase("Income")) {
                            System.out.print("Enter source: ");
                            String source = sc.nextLine().trim();
                            service.addTransaction(new Income(id, date, amount, category, source));
                        } else {
                            System.out.print("Enter payment mode: ");
                            String paymentMode = sc.nextLine().trim();
                            service.addTransaction(new Expense(id, date, amount, category, paymentMode));
                        }

                        System.out.println("Transaction added successfully.");

                        Category catBudget = new Category(category, 1000); // set your budget limit here
                        try {
                            service.checkBudgetLimit(catBudget, date.substring(0,7)); // month = yyyy-MM
                        } catch (OverBudgetException e) {
                            System.out.println(e.getMessage()); // prints: Budget exceeded for category
                        }
                    
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    service.showAllTransactions();
                    break;

                case 3:
                    System.out.print("Enter category to search: ");
                    String cat = sc.nextLine().trim();
                    service.searchByCategory(cat);
                    break;

                case 4:
                    try {
                        System.out.print("Enter month (yyyy-MM): ");
                        String month = sc.nextLine().trim();
                        double income = service.calculateTotalIncome(month);
                        double expense = service.calculateTotalExpense(month);
                        double savings = service.calculateSavingsRatio(month);
                        Map<String, Double> catTotals = service.groupByCategory(month);

                        MonthlyReport report = new MonthlyReportBuilder()
                                .setMonth(month)
                                .setTotalIncome(income)
                                .setTotalExpense(expense)
                                .setSavingsRatio(savings)
                                .setCategoryTotals(catTotals)
                                .build();

                        report.generateMonthlyReport(month);

                    } catch (Exception e) {
                        System.out.println("Error generating report: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Personal Finance Manager!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}