import java.util.Scanner;

public class PhysicsGradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variables to store counts for each remark (1 to 9) 
        int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0;
        int count6 = 0, count7 = 0, count8 = 0, count9 = 0;

        int studentCounter = 1;

        // Process scores for exactly five (5) students using a while loop 
        while (studentCounter <= 5) {
            System.out.println("\n--- Entry for Student " + studentCounter + " ---");
            
            // i) Prompt user to enter a student's score out of 100 [cite: 34]
            System.out.print("Enter score (0-100): ");
            int score = input.nextInt();

            String grade = "";
            int remark = 0;

            // ii) Determine the grade and remark using if-else-if control statements [cite: 35]
            // Logic based on the O-Level grading system table provided 
            if (score >= 80 && score <= 100) {
                grade = "D1";
                remark = 1;
                count1++;
            } else if (score >= 75 && score <= 79) {
                grade = "D2";
                remark = 2;
                count2++;
            } else if (score >= 66 && score <= 74) {
                grade = "C3";
                remark = 3;
                count3++;
            } else if (score >= 60 && score <= 65) {
                grade = "C4";
                remark = 4;
                count4++;
            } else if (score >= 50 && score <= 59) {
                grade = "C5";
                remark = 5;
                count5++;
            } else if (score >= 45 && score <= 49) {
                grade = "C6";
                remark = 6;
                count6++;
            } else if (score >= 35 && score <= 44) {
                grade = "P7";
                remark = 7;
                count7++;
            } else if (score >= 30 && score <= 34) {
                grade = "P8";
                remark = 8;
                count8++;
            } else if (score >= 0 && score <= 29) {
                grade = "F";
                remark = 9;
                count9++;
            } else {
                System.out.println("Invalid score entered. Please enter a value between 0 and 100.");
                continue; // Skip the rest of the loop and re-prompt for this student index
            }

            // iii) Display the individual score, corresponding grade, and remark [cite: 36]
            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
            System.out.println("Remark: " + remark);

            studentCounter++;
        }

        // ii) After all entries, display a summary showing how many students scored each grade 
        System.out.println("\n-------------------------------------");
        System.out.println("        GRADING SUMMARY");
        System.out.println("---------------------------------------");
        System.out.println("Remark 1 (D1): " + count1 + " students");
        System.out.println("Remark 2 (D2): " + count2 + " students");
        System.out.println("Remark 3 (C3): " + count3 + " students");
        System.out.println("Remark 4 (C4): " + count4 + " students");
        System.out.println("Remark 5 (C5): " + count5 + " students");
        System.out.println("Remark 6 (C6): " + count6 + " students");
        System.out.println("Remark 7 (P7): " + count7 + " students");
        System.out.println("Remark 8 (P8): " + count8 + " students");
        System.out.println("Remark 9 (F):  " + count9 + " students");
        System.out.println("====================================");

        input.close();
    }
}