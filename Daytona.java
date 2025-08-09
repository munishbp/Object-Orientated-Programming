import java.util.*;
/*
* Munish Persaud
* COP 3330
* 8/29/24
* Assignment 0
*/
public class Daytona {
    public static void main(String[] args) {
        System.out.println("Welcome to Daytona Beach!");
        Scanner scanner= new Scanner(System.in);
        int option=0;
        while(option!=4){
            System.out.println("What would you like to do?");
            System.out.println("1.Drive on the Beach\n2.Play Disc Golf\n3.See the race.\n4.Exit\n");
            option=scanner.nextInt();
            if(option==1){
                System.out.println("What time did Knightro get to the beach?");
                int time=scanner.nextInt();
                if(time>=9&&time<=18){
                    System.out.println("Enjoy your drive!");
                }
                else{
                    System.out.println("Oh no! The beach is closed.");
                }
            }
            if(option==2){
                System.out.println("Welcome to the park!");
                int distance=499;
                System.out.println("There is "+distance+" feet left until the basket.");
                while(distance!=0){
                    System.out.println("How far did you throw?");
                    int thrown=scanner.nextInt();
                    distance=Math.abs(distance-thrown);
                    if(distance!=0){
                        System.out.println("There is "+distance+" feet left until the basket.");
                    }
                }
                System.out.println("You made it in!");
            }
            if(option==3){
                System.out.println("How many laps are left?");
                int laps=scanner.nextInt();
                for(int i=0;i<laps;i++){
                    System.out.println("There are "+(laps-i)+" laps left.");
                }
                System.out.println("Finished!");
            }
            if(option==4){
                System.out.println("Goodbye!");
                break;
            }



        }
    }
}