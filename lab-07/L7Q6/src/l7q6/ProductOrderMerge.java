package l7q6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ProductOrderMerge {

    public static void main(String[] args) {
        
        String[] ids = new String[100];
        String[] names = new String[100];
        double[] prices = new double[100];
        int count = 0;
        
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader("product.txt"));
            String line;
            
             while ((line = inputStream.readLine()) != null && count < ids.length) {
                String[] parts = line.split(",");
                ids[count] = parts[0];
                names[count] = parts[1];
                prices[count] = Double.parseDouble(parts[2]);
                count++;
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("product.txt was not found");
            return;
        } catch (IOException e) {
            System.out.println("Error reading product.txt");
            return;
        }

        try {
            BufferedReader inputStream = new BufferedReader(new FileReader("order.txt"));
            System.out.printf("%-10s %-22s %8s %13s %10s%n", "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");
            String line;
            while ((line = inputStream.readLine()) != null) {
                String[] parts = line.split(",");
                String productId = parts[1];
                int quantity = Integer.parseInt(parts[2]);
                int index = -1;
                for (int i = 0; i < count && index == -1; i++) {
                    if (ids[i].equals(productId)) {
                        index = i;
                    }
                }
                if (index == -1) {
                    System.out.println(parts[0] + ": product " + productId + " is not in product.txt");
                } else {
                    System.out.printf("%-10s %-22s %8d %13.2f %10.2f%n", productId, names[index],
                            quantity, prices[index], quantity * prices[index]);
                }
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println("order.txt was not found");
        } catch (IOException e) {
            System.out.println("Error reading order.txt");
        }
    }
}
