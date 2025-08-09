/*  Munish Persaud
 * 10/20/24
 * COP 3330
 * Assignment 4: File I/O & Linked Lists
 */



public class Customer {
   private String name;
   private boolean returns;

   Customer(String  name, boolean returns){
       this.name=name;
       this.returns=returns;
   }

   String  getName(){
       return this.name;
   }

   boolean getReturns(){
       return this.returns;
   }

}