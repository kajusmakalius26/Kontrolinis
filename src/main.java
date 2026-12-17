import java.util.InputMismatchException;
import java.util.Scanner;
public class main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        //int[][] DICEDIAL = new int[7][3];
        int[][] DICEDIAL = {
                {4, 2, 2},
                {4, 4, 4},
                {5, 2, 3}
        };
        System.out.println(DiceDialProduct(DICEDIAL));
        System.out.println(duplicateNum(DICEDIAL, 0));
        System.out.println(compress("1"));

        String[] scores = {"7", "56", "6y", "34"};
        System.out.println("\n");
        System.out.println(averageScore(scores));

    }

    public static long DiceDialProduct (int[][] a) {
        long product = 1;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                product = product * a[i][j];
            }
        }
        return product;
    }

    public static int duplicateNum(int[][] DICEDIAL, int R) {
        int[] seenDigits = new int[DICEDIAL[R].length];

        for (int i = 0; i < DICEDIAL[R].length; i++) {
            for (int j = 0; j < seenDigits.length; j++) {
                if (DICEDIAL[R][i] == seenDigits[j]) {
                    return seenDigits[j];
                }
                else {
                    seenDigits[i] = DICEDIAL[R][i];
                }
            }
        }
        return 0;
    }

    public static String compress(String rolls) {
        String ats = "";
        char prevChar;
        char currChar;
        int count = 1;
        for (int i = 1; i < rolls.length(); i++) {
            currChar = rolls.charAt(i);
            prevChar = rolls.charAt(i-1);
            if (currChar == prevChar) {
                count++;
            }
            else {
                ats = ats + prevChar + "(" + count + ")";
                count = 1;
            }
            if (i == rolls.length() - 1) {
                ats = ats + prevChar + "(" + count + ")";
            }
        }
        if (rolls.length() == 1) {
            ats = ats + rolls.charAt(0) + "(1)";
        }
        return ats;
    }

    public static double averageScore(String[] scores) {
        int total = 0;
        for (int i = 0; i < scores.length; i++) {
            try {
                total += Integer.parseInt(scores[i]);
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid score: " + scores[i]);
            }
        }
        if (scores.length == 0) {
            return 0.0;
        }
        else {
            return total / scores.length;
        }
    }





}
