/*
* Munish Persaud
* 10/22/24
* Assignment 5: Stacks
* COP 3330
*/


import java.util.Stack;


public class WordScramble {

        public static String encode(String input) {

            // create a stack object
            //my stack object to hold vowels
            Stack<String> vowel = new Stack<String>();

            // create a string or a StringBuilder object
            //string builder. i think i used it right. wasnt in lecture
            StringBuilder latin = new StringBuilder();


            // iterate over the input string looking at each character
            for (int i = 0; i < input.length(); i++) {
                //method of looking at each character in the string
                char inspection = input.charAt(i);
                //pops vowel from stack to the string builder
                if (String.valueOf(inspection).equals("2")) {
                    latin.append(vowel.pop());

                }
                //adds vowel to stack
                else if(String.valueOf(inspection).equals("a")||String.valueOf(inspection).equals("e")||String.valueOf(inspection).equals("i")||String.valueOf(inspection).equals("o")||String.valueOf(inspection).equals("u")){
                    vowel.push(String.valueOf(inspection));
                }
                //didnt know how else not to include 1 into the strings
                else if(String.valueOf(inspection).equals("1")){
                }
                //otherwise everything but 1,2 and vowels get added to stringbuilder
                else{
                    latin.append(inspection);
                }


            }


            // if it is a 2, add to the string/StringBuilder what pops out of stack
            // if it is a vowel, add it to the stack
            // otherwise if none of these are true, then add that value to the string.

            // Return the string/stringbuilder (if using string builder return the string)

            return String.valueOf(latin);
        }


        public static void main(String[] args) {
            System.out.println(encode("1top2"));
            System.out.println(encode("11top2e1cat22"));
            System.out.println(encode("111tom2op2it2"));
            System.out.println(encode("11top2i1tom22"));
        }
}

