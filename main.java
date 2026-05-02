import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MinHeap heap = new MinHeap();

        System.out.print("Enter input file name (or press Enter to skip): ");
        String fileName = input.nextLine().trim();

        if (!fileName.isEmpty()) {
            loadFromFile(heap, fileName);
        }

        boolean running = true;

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Insert employee");
            System.out.println("2. Delete employee by ID");
            System.out.println("3. Display heap");
            System.out.println("4. Display sorted list (heap sort)");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter employee ID: ");
                    int id = Integer.parseInt(input.nextLine());

                    System.out.print("Enter hourly rate: ");
                    double rate = Double.parseDouble(input.nextLine());

                    heap.insert(new Employee(id, rate));
                    System.out.println("Employee added.");
                    break;

                case "2":
                    System.out.print("Enter employee ID to delete: ");
                    int deleteId = Integer.parseInt(input.nextLine());

                    if (heap.deleteById(deleteId)) {
                        System.out.println("Employee deleted.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case "3":
                    System.out.println("\nHeap contents:");
                    heap.displayHeap();
                    break;

                case "4":
                    System.out.println("\nSorted employees (by ID):");
                    ArrayList<Employee> sorted = heap.heapSort();
                    for (Employee e : sorted) {
                        System.out.println(e);
                    }
                    break;

                case "5":
                    running = false;
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }

    private static void loadFromFile(MinHeap heap, String fileName) {
        try {
            Scanner fileInput = new Scanner(new File(fileName));

            while (fileInput.hasNext()) {
                int id = fileInput.nextInt();
                double rate = fileInput.nextDouble();

                heap.insert(new Employee(id, rate));
            }

            fileInput.close();
            System.out.println("Data loaded from file.");

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        }
    }
}