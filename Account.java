import java.util.*;

/*
 * Munish Persaud
 * COP 3330
 * Assignment 2
 * 9/13/24
 **/

public class Account {//account class with the 3 priv variables
    private String name;
    private double balance;
    private double interestRate;

//constructor holding name, IR, and balance as well as taking in the name and IR
    public Account(String name, double interestRate){
        this.name=name;
        this.interestRate=interestRate;
        this.balance=0;
    }

    //deposit using true or false in Bank class to determine what gets executed
    public boolean deposit(double deposit){
        if (deposit<=0){
            return false;
        }
        this.balance+=deposit;
        return true;
    }

    //withdraw using true or false in Bank class to determine what gets executed
    public boolean withdraw(double withdraw){
        if((this.balance-withdraw)<=0||withdraw<=0){
            return false;
        }
        this.balance-=withdraw;
        return true;
    }

    //balance getter
    public double getBalance(){
        return this.balance;
    }


    //name getter
    public String getName(){
        return this.name;
    }


    //calc interest function only taking in months. 12 is 12.0 to function as floating point division, if not would do integer division.
    public void calcInterest(int months){
        double interestPeriod=(this.interestRate*(months/12.0))/100.0;
        double newTotal=this.balance*(1+interestPeriod);
        this.balance=newTotal;
    }



}
