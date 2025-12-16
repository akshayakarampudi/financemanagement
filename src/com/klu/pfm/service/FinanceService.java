 package com.klu.pfm.service;

import com.klu.pfm.io.CSVReader;
import com.klu.pfm.model.Transaction;
import com.klu.pfm.model.Income;
import com.klu.pfm.model.Expense;
import com.klu.pfm.model.Category;
import com.klu.pfm.exception.OverBudgetException;
import com.klu.pfm.util.CurrencyValidator;
import com.klu.pfm.util.DateUtil;
import com.klu.pfm.io.CSVWriter;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

public class FinanceService {

    private List<Transaction> transactions = new ArrayList<>();

    
    private static final String CSV_PATH = 
        "C:\\Users\\a\\eclipse-workspace\\OOP JAVA DAY-1\\OOP JAVA DAY-1\\java\\PersonalFinanceManager\\transactions.csv";

    // Add a new transaction
    public void addTransaction(Transaction t) throws Exception {
        CurrencyValidator.validate(t.getAmount());  // Check if amount > 0
        DateUtil.validate(t.getDate());             // Validate date format
        transactions.add(t);

        // ✅ Write to CSV every time a transaction is added
        CSVWriter.write(CSV_PATH, t);
    }

    // Add sample transactions (for testing)
    public void addSampleData() {
        if (!transactions.isEmpty()) return;
        try {
            addTransaction(new Income("I01", "2024-01-01", 50000, "Salary", "Company"));
            addTransaction(new Expense("E01", "2024-01-02", 60000, "Food", "UPI"));
            addTransaction(new Expense("E02", "2024-01-05", 3000, "Transport", "Cash"));
            System.out.println("Sample transactions added.");
        } catch (Exception e) {
            System.out.println("Error adding sample: " + e.getMessage());
        }
    }

    // Get transactions for a given month (yyyy-MM)
    private List<Transaction> getTransactionsByMonth(String month) {
        return transactions.stream()
                .filter(t -> t.getDate().startsWith(month))
                .collect(Collectors.toList());
    }

    // Calculate total income for a month
    public double calculateTotalIncome(String month) {
        return getTransactionsByMonth(month).stream()
                .filter(t -> t instanceof Income)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // Calculate total expense for a month
    public double calculateTotalExpense(String month) {
        return getTransactionsByMonth(month).stream()
                .filter(t -> t instanceof Expense)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // Calculate savings ratio (income-expense)/income
    public double calculateSavingsRatio(String month) {
        double income = calculateTotalIncome(month);
        double expense = calculateTotalExpense(month);
        if (income == 0) return 0;
        return (income - expense) / income;
    }

    // Group transactions by category and sum amounts
    public Map<String, Double> groupByCategory(String month) {
        return getTransactionsByMonth(month).stream()
                .collect(Collectors.groupingBy(Transaction::getCategory,
                        Collectors.summingDouble(Transaction::getAmount)));
    }

    // Check if a category exceeds its budget
    public void checkBudgetLimit(Category c, String month) throws OverBudgetException {
        double total = getTransactionsByMonth(month).stream()
                .filter(t -> t.getCategory().equalsIgnoreCase(c.getName()))
                .mapToDouble(Transaction::getAmount)
                .sum();
        if (total > c.getBudgetLimit()) {
            throw new OverBudgetException("Budget exceeded for category: " + c.getName());
        }
    }

    // Show all transactions
    public void showAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }
        System.out.println("\n--- All Transactions ---");
        for (Transaction t : transactions) {
            String extra = t instanceof Income ? ((Income) t).getSource() : ((Expense) t).getPaymentMode();
            System.out.println(t.getType() + " | " + t.getDate() + " | " + t.getCategory() + " | " + t.getAmount() + " | " + extra);
        }
    }

    // Search transactions by category
    public void searchByCategory(String category) {
        List<Transaction> list = transactions.stream()
                .filter(t -> t.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        if (list.isEmpty()) {
            System.out.println("No transactions found for category: " + category);
            return;
        }
        for (Transaction t : list) {
            String extra = t instanceof Income ? ((Income) t).getSource() : ((Expense) t).getPaymentMode();
            System.out.println(t.getType() + " | " + t.getDate() + " | " + t.getCategory() + " | " + t.getAmount() + " | " + extra);
        }
    }

    // Load transactions from CSV
    public void loadFromCSV(String filePath) {
        transactions.clear();   // ✅ Clear old data first

        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("CSV file not found, starting with empty transactions.");
            return;
        }

        List<String[]> rows = CSVReader.read(filePath);

        for (String[] r : rows) {
            try {
                String type = r[0];
                String id = r[1];
                String date = r[2];
                double amount = Double.parseDouble(r[3]);
                String category = r[4];
                String extra = r[5];

                if (type.equalsIgnoreCase("Income")) {
                    transactions.add(new Income(id, date, amount, category, extra));
                } else if (type.equalsIgnoreCase("Expense")) {
                    transactions.add(new Expense(id, date, amount, category, extra));
                }

            } catch (Exception e) {
                System.out.println("Skipping invalid CSV row");
            }
        }
    }
}