import java.util.Scanner;

public class solutionThree {
    public static void main(String[] args) {
        revNum();
    }
    // *** ( Q3 ) REVERSE THE GIVEN INTEGER TAKEN FROM SCANNER CLASS
    // Logic :  Read integer input. Initialize 'rev' to 0. While input != 0, pick the last digit (input % 10),
    //          append to 'rev' by shifting left (rev * 10) and adding digit. Then remove last digit (input /= 10).
    //          Loop ends when input becomes 0. Print final 'rev' as reversed number.
    // INPUT :  Input is taken from scanner , in this question the input is 876
    // OUTPUT:  Output should be input in reversed form , in this question the output is 678
   public static void revNum(){
        Scanner in= new Scanner(System.in);
        System.out.print("Enter the number : ");
        int input=in.nextInt();
        int rev=0;
        while (input!=0){
            rev = rev*10 + input%10;
            input=input/10;
        }
        System.out.println("Reversed number  : "+ rev);
}













}
