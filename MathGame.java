import java.util.*;

/*
* Munish Persaud
* COP 3330
* Assignment 1 Math Games
* 9//24
* */
public class MathGame {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Welcome to random number generator!");
        System.out.println("How many values would you like to use: ");
        int n=scanner.nextInt();
        int[] gameArray=new int[n];
        Random rand=new Random();

        for(int i=0;i<n;i++){//loops for len of array
            gameArray[i]=5+rand.nextInt(16);//rand will go 0-15 then add 5 gets you 5-20.
        }

        System.out.println("Created!");
        int option=0;
        while(option!=5){//5 is exit
            System.out.println("Select your option:");
            System.out.println("1. Play Game\n2. Swap Values\n3. New Values\n4. Sort\n5. Exit");
            option=scanner.nextInt();
            if(option==1){
                System.out.println("Add these values:");
                print(gameArray);//print call
                int sum=0;
                for(int i=0;i<gameArray.length;i++){//method of adding every index in array
                    sum+=gameArray[i];
                }
                int answer=scanner.nextInt();//takes in answer
                if(answer==sum){//if you get correct answer print this
                    System.out.println("That is correct!\n");
                }
                else{//else tell them they're dumb and wrong and show them the answer
                    System.out.println("That was incorrect. The value adds to: "+sum+"\n");
                }
            }
            if(option==2){
                System.out.println("Current:");
                print(gameArray);
                System.out.println("\nHow many swaps?");
                int swaps=scanner.nextInt();
                for(int i=0;i<swaps;i++){//method for swapping x amount of times by getting two rand indexes, holding one as time, swapping one then holding temp and swapping again
                    int rand1=rand.nextInt(n);
                    int rand2=rand.nextInt(n);
                    int temp=gameArray[rand1];
                    gameArray[rand1]=gameArray[rand2];
                    gameArray[rand2]=temp;
                }
                System.out.println("Final:");
                print(gameArray);
                System.out.println("\n");//new line after every choice input
            }
            if(option==3){
                System.out.println("New Values: ");
                for(int i=0;i<n;i++){//gets new values in every index by the same bounds
                    gameArray[i]=5+rand.nextInt(15);
                }
                print(gameArray);
                System.out.println("\n");//new line after every choice input
            }
            if(option==4){
                System.out.println("Current: ");//before sorted
                print(gameArray);
                System.out.println(" ");//used to match spacing on webcourses
                System.out.println("Final: ");//after sorted
                Arrays.sort(gameArray);
                print(gameArray);//call last print method after sorting
                System.out.println("\n");//new line after every choice input
            }

            if(option==5){
                break;
            }
        }
        System.out.println("Goodbye");


    }
    public static void print(int[] array){//method for printing by passing in the array and printing every index on the same line
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }

    }
}