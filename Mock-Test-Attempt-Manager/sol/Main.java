import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        {
            int i = 1, tot = 3, max = 0, j = 1, c = 0;
            do {
                // int correct = s.nextInt();
                // int incorrect = s.nextInt();
                // int score = s.nextInt();
                System.out.println("Attempt " + i);
                System.out.println("Score: ");
                int score = s.nextInt();
                if (score > max) {
                    max = score;
                    c = i;
                }
                if (score >= 60) {
                    System.out.println("Result: Passed");
                    break;
                } else {
                    System.out.println("Result: Failed");
                }
                tot = 3 - j;
                System.out.println("Remaining Attempts: " + tot);
                i++;
                j++;
                System.out.println(" ");
            } while (i <= 3);
            System.out.println("Best Score: " + max);
            if (max >= 60) {
                System.out.println("Final Result: MOCK TEST CLEARED");
                System.out.println("Message: Student passed on attempt " + c + ".");
            } else
                System.out.println("Final Result: MOCK TEST NOT CLEARED");
        }

    }

}
