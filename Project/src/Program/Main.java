package Program;

import Entities.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter file path: ");
        String path = sc.nextLine();

        List<Product> list = new ArrayList<>();


       try (BufferedReader br = new BufferedReader(new FileReader(path))){
           String line = br.readLine();
           while (line != null){
               String[] fields = line.split(",");

               String name = fields[0];
               Double price = Double.parseDouble(fields[1]);
               Integer quantity = Integer.parseInt(fields[2]);

               Product product = new Product(name, price, quantity);
               list.add(product);

               line = br.readLine();
           }
       }catch (IOException e){
           System.out.println("Error reading file: " + e.getMessage());
       }

        File originPath = new File(path);
        String outFolder = originPath.getParent() + "\\summary.csv";
        new File(outFolder).mkdir();

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(outFolder))){
            for (Product product : list){
                bw.write(product.getName() + "," + product.getPrice() + "," + product.getQuantity() + "," + product.totalValue() + "\n");
            }
            System.out.println("File saved successfully!" + outFolder);
        }catch (IOException e){
            System.out.println("Error saving file: " + e.getMessage());
        }

    }
}