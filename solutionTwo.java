import java.util.Scanner;

public class solutionTwo {
    public static void main(String[] args) {
        checkNum();
    }
    //     *** ( Q2 ) check whether the given input is positive or negative integer ?
    //     Logic  :  Use Scanner to get input from user. Apply if-else for conditions to check
    //               If input > 0, print "Positive". Else if input < 0, print "Negative". Otherwise, print "Zero"
    //     INPUT  :  ENTER A VALID INTEGER WITH POSITIVE OR NEGATIVE SIGN
    //     OUTPUT :  OUTPUT IS GIVEN POSITIVE OR NEGATIVE BASED ON THE INTEGER INPUT
    public static void checkNum() {
        Scanner in = new Scanner(System.in);
        System.out.print(" Please input number : ");
        int inputnum = in.nextInt();
        if (inputnum > 0) {
            System.out.println(" Positive ");
        } else if (inputnum < 0) {
            System.out.println(" Negative ");
        } else {
            System.out.println(" Zero ");
        }
    }
}