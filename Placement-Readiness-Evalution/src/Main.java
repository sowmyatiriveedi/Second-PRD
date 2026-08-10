78import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        {
            int i = 1;
            do {
                System.out.print("Student Name: ");
                String name = s.nextLine();
                System.out.print("Academic Percentage: ");
                int academicPer = s.nextInt();
                System.out.print("Attendance Percentage: ");
                int attendancePer = s.nextInt();
                System.out.print("Active Backlogs: ");
                int backlog = s.nextInt();
                System.out.print("Project Completed: ");
                boolean project = s.nextBoolean();
                System.out.print("Communication Score: ");
                int communication = s.nextInt();
                System.out.print("Aptitude Score: ");
                int aptitude = s.nextInt();
                s.nextLine();
                System.out.println("PLACEMENT READINESS REPORT");
                System.out.println("");
                System.out.println("Student Name: " + name);
                boolean acadper = academicPer >= 60;
                boolean attePer = attendancePer >= 75;
                boolean back = backlog == 0;
                boolean proj = project == true;
                boolean comm = communication >= 60;
                boolean apt = aptitude >= 60;
                String a = (acadper) ? "Academic Status: Eligible" : "Academic Status: Not Eligible";
                String b = (attePer) ? "Attendance Status: Eligible" : "Attendance Status: Not Eligible";
                String c = (back) ? "Backlog Status: Eligible" : "Backlog Status: Not Eligible";
                String d = (proj) ? "Project Status: Completed" : "Project Status: Not Completed";
                String e = (comm) ? "Communication Status: Eligible" : "Communication Status: Not Eligible";
                String f = (apt) ? "Aptitude Status: Eligible" : "Aptitude Status: Not Eligible";
                System.out.println(a);
                System.out.println(b);
                System.out.println(c);
                System.out.println(d);
                System.out.println(e);
                System.out.println(f);
                if (acadper && attePer && back && proj && comm && apt) {
                    System.out.println("Final Result: PLACEMENT READY");
                    System.out.println("Message: All placement requirements are satisfied.");
                } else {
                    System.out.println("Final Result: NOT PLACEMENT READY");
                    System.out.println("Areas to Improve:");
                }
                if (!acadper) {
                    System.out.println("Academic Percentage");
                }
                if (!attePer) {
                    System.out.println("Attendance Percentage");
                }
                if (!back) {
                    System.out.println("Backlog Status");
                }
                if (!proj) {
                    System.out.println("Project Status");
                }
                if (!comm) {
                    System.out.println("Communication Status");
                }
                if (!apt) {
                    System.out.println("Aptitude Status");
                }
                i++;
            } while (i <= 2);

        }

    }
}
