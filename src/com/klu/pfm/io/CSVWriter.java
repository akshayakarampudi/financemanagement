 package com.klu.pfm.io;

import java.io.File;
import java.io.FileWriter;
import com.klu.pfm.model.*;

public class CSVWriter {

    public static void write(String filePath, Transaction t) {
        try {
            File file = new File(filePath);
            boolean isNewFile = !file.exists() || file.length() == 0;

            FileWriter fw = new FileWriter(filePath, true);

            // write header only once
            if (isNewFile) {
                fw.write("Type,Id,Date,Amount,Category,Extra\n");
            }

            if (t instanceof Income) {
                Income i = (Income) t;
                fw.write("Income," + i.getId() + "," + i.getDate() + "," +
                        i.getAmount() + "," + i.getCategory() + "," +
                        i.getSource() + "\n");
            } else {
                Expense e = (Expense) t;
                fw.write("Expense," + e.getId() + "," + e.getDate() + "," +
                        e.getAmount() + "," + e.getCategory() + "," +
                        e.getPaymentMode() + "\n");
            }

            fw.close();
        } catch (Exception e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }
}