package elitesaccoinvestment;

import java.util.Scanner;

public class EliteSACCOInvestment {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            final double INTEREST_RATE = 0.05; // 5% interest rate
            
            System.out.println("=== ELITE SACCO TEACHERS INVESTMENT CALCULATOR ===");
            System.out.println("Interest Rate: 5% per period\n");
            
            // Part (i): Using For Loop
            System.out.println("--- PART (i): INVESTMENT CALCULATION USING FOR LOOP ---");
            System.out.print("Enter the number of teachers: ");
            int numTeachers = scanner.nextInt();
            
            // For Loop implementation
            for (int i = 1; i <= numTeachers; i++) {
                System.out.println("\n--- Teacher " + i + " ---");
                System.out.print("Enter principal amount (UGX): ");
                double principal = scanner.nextDouble();
                System.out.print("Enter investment time (years): ");
                int time = scanner.nextInt();
                
                // Calculate future value: A = P(1 + r)^t
                double futureValue = principal * Math.pow(1 + INTEREST_RATE, time);
                
                System.out.printf("Investment Details for Teacher %d:%n", i);
                System.out.printf("Principal: UGX %.2f%n", principal);
                System.out.printf("Time: %d years%n", time);
                System.out.printf("Future Value: UGX %.2f%n", futureValue);
            }
            
            // Part (ii): Using While Loop
            System.out.println("\n\n--- PART (ii): INVESTMENT CALCULATION USING WHILE LOOP ---");
            String continueInput = "yes";
            int teacherCount = 1;
            
            // While Loop implementation
            while (continueInput.equalsIgnoreCase("yes")) {
                System.out.println("\n--- Teacher " + teacherCount + " ---");
                System.out.print("Enter principal amount (UGX): ");
                double principal = scanner.nextDouble();
                System.out.print("Enter investment time (years): ");
                int time = scanner.nextInt();
                
                // Calculate future value: A = P(1 + r)^t
                double futureValue = principal * Math.pow(1 + INTEREST_RATE, time);
                
                System.out.printf("Investment Details for Teacher %d:%n", teacherCount);
                System.out.printf("Principal: UGX %.2f%n", principal);
                System.out.printf("Time: %d years%n", time);
                System.out.printf("Future Value: UGX %.2f%n", futureValue);
                
                // Ask if user wants to continue
                System.out.print("\nDo you want to enter another teacher? (yes/no): ");
                continueInput = scanner.next();
                teacherCount++;
            }
            
            System.out.println("\nThank you for using Elite SACCO Investment Calculator!");
        } // 5% interest rate
    }
}