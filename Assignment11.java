import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.*;
import java.util.*;
import java.util.ArrayList;

//Assignment11
/*1. Write a Java program to read the contents of a text file and display it on the console.
2. Write a Menu driven Java program a) to read content from the user and write it into another file and b) from the file
to another file c) to modify the content of a file d) to search for a particular word in a file and display how many times it
appears e) read the content(List of Electronic Products) of a .txt file and copy them to the .csv file.
3. Write a Java program that reads a file and prints the number of lines, words, and characters.
4. Write a Java program to append a text read from the user to an existing file without overwriting the original content5. Design a Java application to manage a product inventory system using file handling and object serialization.
Create a class Product with the following attributes:
--->int productId
--->String name
--->double price
--->int quantity
a. Ensure the class implements the Serializable interface.
b. Methods:
--->Add a Product: Accept product details from the user and write the object to a file (products.dat).
--->View All Products: Read all product objects from the file and display them.
--->Search Product by ID: Search for a product by productId in the file and display its details if found.
--->Update Product: Locate a product in the file using the ID, update its price or quantity, and save the changes back to
the file.
--->Delete Product: Remove a product object from the file by ID (involves rewriting the file).
--->Use proper exception handling and ensure that object serialization and deserialization are handled safely and
efficiently*/

//1. Write a Java program to read the contents of a text file and display it on the console.

class ReadFileExample {
    public static void main(String[] args) {
        // Specify the file path here
        String filePath = "C:/Users/Welcome/Desktop/java/arithmetic.text"; // change to your file name

        try {
            // Create FileReader and BufferedReader
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("File contents:");
            while ((line = br.readLine()) != null) {
                System.out.println(line); // Display each line
            }

            // Close the reader
            br.close();
            fr.close();
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
/*2. Write a Menu driven Java program a) to read content from the user and write it into another file and b) from the file
to another file c) to modify the content of a file d) to search for a particular word in a file and display how many times it
appears e) read the content(List of Electronic Products) of a .txt file and copy them to the .csv file.*/





class FileMenuProgram {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== File Operations Menu ===");
            System.out.println("1. Write content from user to file");
            System.out.println("2. Copy content from one file to another");
            System.out.println("3. Modify content of a file");
            System.out.println("4. Search for a word in a file");
            System.out.println("5. Copy product list from .txt to .csv");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    writeFromUser();
                    break;
                case 2:
                    copyFile();
                    break;
                case 3:
                    modifyFile();
                    break;
                case 4:
                    searchWord();
                    break;
                case 5:
                    txtToCsv();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // a) Write content from user into a file
    static void writeFromUser() {
        try {
            System.out.print("Enter file path + name to write (e.g., C:/Users/Welcome/Desktop/java/userfile.txt): ");
            String fileName = sc.nextLine();
            System.out.println("Enter content (type 'END' to stop):");

            FileWriter fw = new FileWriter(fileName);
            String line;
            while (!(line = sc.nextLine()).equals("END")) {
                fw.write(line + "\n");
            }
            fw.close();
            System.out.println("Content written to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // b) Copy one file to another
    static void copyFile() {
        try {
            System.out.print("Enter source file path + name: ");
            String src = sc.nextLine();
            System.out.print("Enter destination file path + name: ");
            String dest = sc.nextLine();

            FileReader fr = new FileReader(src);
            BufferedReader br = new BufferedReader(fr);
            FileWriter fw = new FileWriter(dest);

            String line;
            while ((line = br.readLine()) != null) {
                fw.write(line + "\n");
            }

            br.close();
            fw.close();
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }

    // c) Modify file content
    static void modifyFile() {
        try {
            System.out.print("Enter file path + name to modify: ");
            String fileName = sc.nextLine();

            List<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
            br.close();

            System.out.println("Current file content:");
            for (String l : lines) {
                System.out.println(l);
            }

            System.out.println("Enter new content (type 'END' to stop):");
            List<String> newLines = new ArrayList<>();
            while (!(line = sc.nextLine()).equals("END")) {
                newLines.add(line);
            }

            FileWriter fw = new FileWriter(fileName);
            for (String l : newLines) {
                fw.write(l + "\n");
            }
            fw.close();

            System.out.println("File modified successfully.");
        } catch (IOException e) {
            System.out.println("Error modifying file: " + e.getMessage());
        }
    }

    // d) Search for a word in file
    static void searchWord() {
        try {
            System.out.print("Enter file path + name: ");
            String fileName = sc.nextLine();
            System.out.print("Enter word to search: ");
            String word = sc.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\W+");
                for (String w : words) {
                    if (w.equalsIgnoreCase(word)) {
                        count++;
                    }
                }
            }
            br.close();
            System.out.println("The word '" + word + "' appears " + count + " times.");
        } catch (IOException e) {
            System.out.println("Error searching file: " + e.getMessage());
        }
    }

    // e) Read list of electronic products from .txt and copy to .csv
    static void txtToCsv() {
        try {
            System.out.print("Enter source .txt file path + name: ");
            String txtFile = sc.nextLine();
            System.out.print("Enter destination .csv file path + name: ");
            String csvFile = sc.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(txtFile));
            FileWriter fw = new FileWriter(csvFile);

            String line;
            fw.write("Product Name\n"); // CSV header
            while ((line = br.readLine()) != null) {
                fw.write(line + "\n");
            }

            br.close();
            fw.close();
            System.out.println("Products copied to CSV file successfully.");
        } catch (IOException e) {
            System.out.println("Error converting file: " + e.getMessage());
        }
    }
}

/*//3. Write a Java program that reads a file and prints the number of lines, words, and characters.*/



class FileStats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter file name or full path: ");
        String filePath = sc.nextLine();

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        File file = new File(filePath);

       
        if (!file.exists()) {
            file = new File(System.getProperty("user.dir") + File.separator + filePath);
        }

        
        if (!file.exists()) {
            System.out.println(" File not found: " + filePath);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineCount++;
                charCount += line.length();
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }

            System.out.println("\n File found: " + file.getAbsolutePath());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);

        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
//4. Write a Java program to append a text read from the user to an existing file without overwriting the original content



class AppendToFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // File name or path
            System.out.print("Enter file name or full path: ");
            String fileName = sc.nextLine();

            // Text from user
            System.out.print("Enter text to append: ");
            String text = sc.nextLine();

            // FileWriter in append mode (true)
            FileWriter fw = new FileWriter(fileName, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(text);
            bw.newLine(); // New line after appending
            bw.close();

            System.out.println("Text appended successfully to: " + fileName);
        } catch (IOException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }
}
/*5. Design a Java application to manage a product inventory system using file handling and object serialization.
Create a class Product with the following attributes:
--->int productId
--->String name
--->double price
--->int quantity*/

class Product implements Serializable {
    private static final long serialVersionUID = 1L; // Good practice for Serializable classes
    int productId;
    String name;
    double price;
    int quantity;

    public Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId + ", Name: " + name + ", Price: " + price + ", Quantity: " + quantity;
    }
}

class Products {
    private static final String FILE_NAME = "products.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Product Inventory System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
        sc.close();
    }

    // Add product
    private static void addProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        Product product = new Product(id, name, price, qty);

        List<Product> productList = readProducts();
        productList.add(product);
        writeProducts(productList);

        System.out.println("Product added successfully!");
    }

   
    private static void viewAllProducts() {
        List<Product> productList = readProducts();
        if (productList.isEmpty()) {
            System.out.println("No products found.");
        } else {
            for (Product p : productList) {
                System.out.println(p);
            }
        }
    }

    
    private static void searchProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();

        List<Product> productList = readProducts();
        for (Product p : productList) {
            if (p.productId == id) {
                System.out.println("Product found: " + p);
                return;
            }
        }
        System.out.println("Product not found.");
    }

  
    private static void updateProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        List<Product> productList = readProducts();
        for (Product p : productList) {
            if (p.productId == id) {
                System.out.print("Enter new price: ");
                p.price = sc.nextDouble();
                System.out.print("Enter new quantity: ");
                p.quantity = sc.nextInt();
                writeProducts(productList);
                System.out.println("Product updated successfully!");
                return;
            }
        }
        System.out.println("Product not found.");
    }


    private static void deleteProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        List<Product> productList = readProducts();
        boolean removed = productList.removeIf(p -> p.productId == id);

        if (removed) {
            writeProducts(productList);
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Product not found.");
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Product> readProducts() {
        List<Product> products = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return products;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            products = (List<Product>) ois.readObject();
        } catch (EOFException e) {
           
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading products: " + e.getMessage());
        }
        return products;
    }

    private static void writeProducts(List<Product> products) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(products);
        } catch (IOException e) {
            System.out.println("Error writing products: " + e.getMessage());
        }
    }
}


