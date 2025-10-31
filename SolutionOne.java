public class SolutionOne {
    public static void main(String[] args) {
         printNumbers();
         }
//    ***  ( Q1 ) write a program to print num from 10 to 50 using for loop/ while loop ?
//    LOGIC :  Initialize a 'number' to 10. Use a for loop that continues as long as 'number' <= 50.
//             In each iteration, print the current 'number' value. Increment 'number' by 1 after each print.
//             This outputs integers from 10 to 50 inclusive .
//    INPUT  : NO INPUT IS REQUIRED
//    OUTPUT : PRINTS NUMBERS 10 TO 50

    public static void printNumbers(){
        for (int number=10;number<=50;number++){
        System.out.println(number);
        }
   }
}

