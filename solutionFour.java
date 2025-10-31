import java.util.Scanner;

public class solutionFour {
    static void main(String[] args) {
        SmallestNum();
    }
    //    *** ( Q4 ) find the smallest number among the three numbers from input ?
    //    Logic  : Use Scanner to read three integers: num1, num2, num3.
    //             First check if num1 <= num2 AND num1 <= num3, print num1 if true.
    //             Else check num2 <= num1 AND num2 <= num3, print num2.
    //             Otherwise, print num3 (implicitly smallest).
    //    INPUT  : Enter three valid number when prompted
    //    OUTPUT : Gives the Smallest number among the three numbers from input
       public static void SmallestNum(){
            Scanner in = new Scanner(System.in);
            System.out.print(" First Number , a = ");
            int num1 = in.nextInt();
            System.out.print(" Second number, b = ");
            int num2 = in.nextInt();
            System.out.print(" Third number , c = ");
            int num3 = in.nextInt();

            if (num1 <= num2 && num1 <= num3) {
                System.out.println(num1);
            } else if (num2 <= num1 && num2 <= num3) {
                System.out.println(num2);
            } else {
                System.out.println(num3);
            }
        }
}

