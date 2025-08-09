/*
 * Munish Persaud
 * 10/20/24
 * COP 3330
 * Assignment 4: File I/O & Linked Lists
 */



import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;


public class Store {
    //LL for checkout line
    private static LinkedList<Customer> checkout = new LinkedList<Customer>();
    //LL for returns line
    private static LinkedList<Customer> returns = new LinkedList<Customer>();

    public static void main(String[] args) throws FileNotFoundException {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the filename: ");
        String fileName = scan.nextLine();

        Scanner fileInput = new Scanner(new File(fileName));

        //gets the number at the beginning of txt file
        int numCostumers = Integer.parseInt(fileInput.nextLine());

        //loops through the amount of lines and adds each person and their desired action
        for (int i = 0; i < numCostumers; i++) {
            //turns each line into an array, knows to make new index by the space between words
            String[] intake = fileInput.nextLine().split(" ");
            String name = intake[0];
            boolean returnVar;

            if (intake[1].equals("false")) {
                returnVar = false;
            } else {
                returnVar = true;
            }
            //calls constructor
            Customer c = new Customer(name, returnVar);
            //adds each customer construct to the checkout LL
            checkout.add(c);
        }


        //counter to keep track of when to allow a person to fully return an item.
        //when it hits 2 it will let someone fully return
        int counter = 0;
        //loop  to fully empty both LL
        while (!checkout.isEmpty() || !returns.isEmpty()) {
            if (counter < 2 && !checkout.isEmpty()) {
                //poll retrieves and removes head of LL
                Customer c = checkout.poll();
                //returns but counter is not 2
                if (c.getReturns()) {
                    System.out.println(c.getName() + " was forwarded to the return line.");
                    returns.add(c);
                } else {
                    //checks out
                    System.out.println(c.getName() + " checked out.");
                }
                counter++;
                //make sure returns LL is not empty
            } else if (!returns.isEmpty()) {
                Customer c = returns.poll();
                //allows person to finally return once counter is 2
                System.out.println(c.getName() + " returned an item.");
                //returns counter to 0
                counter = 0;
            } else {
                //returns counter to 0 in any other case
                counter = 0;
            }
        }
    }
}