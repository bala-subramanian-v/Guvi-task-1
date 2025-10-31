public class solutionSix {
    public static void main(String[] args) {
        patternSum();
    }
    // *** ( Q6 ) print the pattern where i,j,k = 5
    // Logic :  Beginner logic: Use outer for loop with i for rows (1 to 5).
    //          For each row i, first inner for loop with k to print decreasing numbers from 5 down to (6-i),
    //          followed by space.
    //          This prints i numbers in decreasing order with spaces.
    //          Then second inner for loop with j to repeat the number (6-i) exactly (5-i) times
    //          After both inner loops, print newline.
    // INPUT : Hardcodes a 5*5 pattern print
    // OUPUT : 5 5 5 5 5
    //         5 4 4 4 4
    //         5 4 3 3 3
    //         5 4 3 2 2
    //         5 4 3 2 1
    public static void patternSum() {
        for (int i = 1; i <= 5; i++) {
            for (int k = 5; k >= (6 - i); k--) {
                System.out.print(k + " ");
            }
            for (int j = 0; j < (5 - i); j++) {
                System.out.print((6 - i) + " ");
            }
            System.out.println();
        }
    }

}






