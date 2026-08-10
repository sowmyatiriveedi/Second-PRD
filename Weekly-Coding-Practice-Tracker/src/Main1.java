import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        {
            // int problemAttend=s.nextInt();
            // int problemSolved=s.nextInt();
            // double practiceHour=s.nextDouble();
            int days = s.nextInt();
            int i = 1, pd = 0, notpd = 0, pda = 0, ps = 0;
            double ph = 0;
            while (i <= days) {
                int problemAttend = s.nextInt();
                pda += problemAttend;
                int problemSolved = s.nextInt();
                ps += problemSolved;
                double practiceHour = s.nextDouble();
                ph = ph + practiceHour;
                if (problemSolved >= 5 && practiceHour >= 2) {
                    pd++;
                } else {
                    notpd++;
                }
                i++;
            }
            System.out.println("WEEKLY CODING PRACTICE REPORT");
            System.out.println("");
            System.err.println("Total Problems Attended: " + pda);
            System.out.println("Total Problems Solved: " + ps);
            double successPer = (double) ps / pda * 100;
            System.out.printf("Success Percentage:  %.2f%%", successPer);
            System.out.println("");
            System.out.println("Total Practice Hours: " + ph);
            double avgPerDay = ph / days;
            System.out.println("Average Problems Solved Per Day: " + avgPerDay);
            System.out.println("Productive Days: " + pd);
            System.out.println("Non-Productive Days: " + notpd);
            if (ps >= 35 && days == 7) {
                System.out.println("Weekly Target: Achieved");
                System.out.println("Consistency Status: Good");
            } else {
                System.out.println("Weekly Target: Not Achieved");
                System.out.println("Consistency Status: Needs Improvement");
            }
        }
    }
}
