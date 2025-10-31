import java.util.Scanner;
public class solutionFive {
    public static void main(String[] args) {
        finalPrice();
    }
    // *** ( Q5 ) Display the final price of the purchase amount based on the discount for that purchase amount?
    // Logic:  Read purchase 'amount' via Scanner. Apply tiered if-else for discounts:
    //         If amount < 500, no discount (print original). Else if 500 <= amount < 1000,
    //         apply 10% off (amount -= amount * 10 / 100).
    //         Else (>1000), apply 20% off (amount -= amount * 20 / 100).
    //         Then print "The final amount = " + amount.
    //INPUT  : Input should be the purchase amount
    //OUTPUT : Output should be final price based on the purchase amount - discount%
    public static void finalPrice(){
        Scanner in=new Scanner(System.in);
        System.out.print("Please enter the purchase amount : ");
        int amount= in.nextInt();
        if (amount<500){
            System.out.println(amount);
        }else if (amount>500 && amount<1000){
            System.out.println(amount-=amount * 10/100);
        }else {
            System.out.println( amount -=amount * 20 / 100);
        }
        System.out.println("The final amount = " + amount );
    }
}








