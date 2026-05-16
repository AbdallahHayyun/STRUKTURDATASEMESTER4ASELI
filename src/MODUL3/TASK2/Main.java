package MODUL3.TASK2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Queue<String> passengerQueue = new LinkedList<>();
        Stack<String> transactionHistory = new Stack<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Railway Ticket Service ===");
            System.out.println("1. Add Passenger");
            System.out.println("2. Display Queue");
            System.out.println("3. Serve Passenger");
            System.out.println("4. Undo Last Transaction");
            System.out.print("Choose menu: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter passenger name: ");
                    String name = scanner.nextLine();
                    passengerQueue.add(name);
                    System.out.println("Passenger added to queue.");
                    break;

                case 2:
                    System.out.println("Current Queue:");
                    if (passengerQueue.isEmpty()) {
                        System.out.println("(Queue is empty)");
                    } else {
                        int i = 1;
                        for (String p : passengerQueue) {
                            System.out.println(i + ". " + p);
                            i++;
                        }
                    }
                    break;

                case 3:
                    if (!passengerQueue.isEmpty()) {
                        String served = passengerQueue.poll();
                        System.out.println("Serving passenger: " + served);
                        transactionHistory.push(served);
                        System.out.println("Transaction saved.");
                    } else {
                        System.out.println("No passengers in queue.");
                    }
                    break;

                case 4:
                    if (!transactionHistory.isEmpty()) {
                        String undone = transactionHistory.pop();
                        System.out.println("Undo transaction for passenger: " + undone);
                        ((LinkedList<String>) passengerQueue).addFirst(undone);
                    } else {
                        System.out.println("No transactions to undo.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}