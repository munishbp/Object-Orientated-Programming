import java.util.*;

/*
* Munish Persaud
* COP 3330
* Assignment 2
* 9/13/24
**/

//Bank class
public class Bank {
    static Scanner scan = new Scanner(System.in);//scanner initialization. made static because using two classes
    public static void main(String[] args){
        Account[] accounts=new Account[5];//Accounts array of size 5
        System.out.println("Welcome to Knightro Banking:");
        int option=0;//options menu to decide which account to manipulate
        int bankMenu=0;//bank menu to decide which bank function to be executed after account is selected
        while(option!=6){//always true till exited with 6
            for(int i=0;i<5;i++){//print for loop. prints empty if its null and otherwise prints the name
                if (accounts[i]==null){
                    System.out.println(i+1+". Empty");
                }
                else{
                    System.out.println(i+1+". "+accounts[i].getName());
                }
            }
            System.out.println("6. Exit program");
            System.out.println("What would you like to do?");
            option=scan.nextInt();
            if(option==6){//check for exit input first because if you dont it'll try to access an array index that doesn't exist and scream at you
                System.out.println("Goodbye.");
                break;
            }
            if(accounts[option-1]==null){//if array index is selected and null it start the whole creation sequence
                System.out.println("Creating a new account.");
                System.out.println("What is the name of the account:");
                String name=scan.next();
                System.out.println("What is the interest rate?");
                double interest=scan.nextDouble();
                accounts[option-1]= new Account(name, interest);
                continue;
            }
            else{//otherwise you get the bank functions menu
                System.out.println("What would you like to do?");
                System.out.println("1. Deposit Funds");
                System.out.println("2. Withdraw Funds");
                System.out.println("3. Check Balance");
                System.out.println("4. Calculate Interest");
                System.out.println("5. Close Account");
                bankMenu=scan.nextInt();
                if(bankMenu==1){//scan in bank function selection in previous line and then based on what happens does that function
                    System.out.println("How much money would you like to deposit?");
                    double deposit=scan.nextDouble();
                    //if true, function in Account executes also. i think this is more efficient than having another validator
                    if(accounts[option-1].deposit(deposit)==true){//all of my indices are option-1 because option access the array and then can access the Account class functions
                        System.out.printf("You have added $%.2f.\n",deposit);
                    }
                    else{
                        System.out.println("This is an invalid amount");
                    }
                }
                if(bankMenu==2){
                    System.out.println("How much would like to withdraw?");
                    double withdraw=scan.nextDouble();
                    if(accounts[option-1].withdraw(withdraw)==true){
                        System.out.printf("You have withdrawn $%.2f.\n",withdraw);
                    }
                    else{
                        System.out.println("This is an invalid amount");
                    }


                }
                if(bankMenu==3){
                    //uses the balance Getter in amount. also you have to print specific decimal places like this and have to manually get a new line now.
                    System.out.printf("You have $%.2f\n",accounts[option-1].getBalance());

                }
                if(bankMenu==4){
                    //take in months. the rest is history
                    System.out.println("How many months have past?");
                    int months=scan.nextInt();
                    accounts[option-1].calcInterest(months);
                    System.out.println("Done.");

                }
                if(bankMenu==5){
                    //only one we don't really need Account for. just return that index to null.
                    accounts[option-1]=null;
                    System.out.println("Account closed.");

                }
            }


        }

        }

    }

