
import java.util.Scanner;

public class campusTrack {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int processAnother;

        do {
            // FR-01: Welcome Screen
            System.out.println("========================================================");
            System.out.println("                    CAMPUSTRACK                         ");
            System.out.println("========================================================");
            System.out.println("       Student Academic Management System               ");
            System.out.println("--------------------------------------------------------");

            // FR-02: Student Profile
            System.out.print("Enter student ID: ");
            String studentId = scanner.next();
            scanner.nextLine(); // Consume pending newline

            System.out.print("Enter full name: ");
            String fullName = scanner.nextLine();

            int age;
            while (true) {
                System.out.print("Enter age: ");
                age = scanner.nextInt();
                if (age >= 15 && age <= 35) {
                    System.out.println("Age accepted.");
                    break;
                }
                System.out.println("Invalid age. Enter a value between 15 and 35.");
            }

            System.out.print("Enter email: ");
            String email = scanner.next();

            int courseChoice;
            String courseName = "";
            double baseFee = 0.0;

            while (true) {
                System.out.println("\nSelect course:");
                System.out.println("1. BCA");
                System.out.println("2. B.Sc Computer Science");
                System.out.println("3. B.E/B.Tech");
                System.out.println("4. MCA");
                System.out.println("5. Other");
                System.out.print("Enter course choice: ");
                courseChoice = scanner.nextInt();

                switch (courseChoice) {
                    case 1:
                        courseName = "BCA";
                        baseFee = 35000.0;
                        break;
                    case 2:
                        courseName = "B.Sc Computer Science";
                        baseFee = 30000.0;
                        break;
                    case 3:
                        courseName = "B.E/B.Tech";
                        baseFee = 50000.0;
                        break;
                    case 4:
                        courseName = "MCA";
                        baseFee = 45000.0;
                        break;
                    case 5:
                        courseName = "Other";
                        baseFee = 25000.0;
                        break;
                    default:
                        System.out.println("Invalid course choice. Select a value from 1 to 5.");
                        continue;
                }
                System.out.println("Course selected: " + courseName);
                break;
            }

            int semester;
            while (true) {
                System.out.print("Enter semester (1-8): ");
                semester = scanner.nextInt();
                if (semester >= 1 && semester <= 8) {
                    break;
                }
                System.out.println("Invalid semester. Enter a value between 1 and 8.");
            }
            scanner.nextLine(); // Consume pending newline

            System.out.print("Enter career goal: ");
            String careerGoal = scanner.nextLine();

            // FR-03: Subject Marks
            System.out.println();
            int javaMarks;
            while (true) {
                System.out.print("Enter Java marks: ");
                javaMarks = scanner.nextInt();
                if (javaMarks >= 0 && javaMarks <= 100) {
                    System.out.println("Java marks accepted.");
                    break;
                }
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
            }

            int sqlMarks;
            while (true) {
                System.out.print("Enter SQL marks: ");
                sqlMarks = scanner.nextInt();
                if (sqlMarks >= 0 && sqlMarks <= 100) {
                    System.out.println("SQL marks accepted.");
                    break;
                }
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
            }

            int webTechMarks;
            while (true) {
                System.out.print("Enter Web Technology marks: ");
                webTechMarks = scanner.nextInt();
                if (webTechMarks >= 0 && webTechMarks <= 100) {
                    System.out.println("Web Technology marks accepted.");
                    break;
                }
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
            }

            int aptitudeMarks;
            while (true) {
                System.out.print("Enter Aptitude marks: ");
                aptitudeMarks = scanner.nextInt();
                if (aptitudeMarks >= 0 && aptitudeMarks <= 100) {
                    System.out.println("Aptitude marks accepted.");
                    break;
                }
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
            }

            int commMarks;
            while (true) {
                System.out.print("Enter Communication marks: ");
                commMarks = scanner.nextInt();
                if (commMarks >= 0 && commMarks <= 100) {
                    System.out.println("Communication marks accepted.");
                    break;
                }
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
            }

            // FR-04: Total and Percentage
            int totalMarks = javaMarks + sqlMarks + webTechMarks + aptitudeMarks + commMarks;
            double percentage = (double) totalMarks / 5.0;

            // FR-05: Subject and Academic Result
            boolean academicPassed = javaMarks >= 35 && sqlMarks >= 35 && webTechMarks >= 35
                    && aptitudeMarks >= 35 && commMarks >= 35 && percentage >= 40.0;
            String academicResult = academicPassed ? "PASSED" : "FAILED";

            // FR-06: Grade Classification
            String grade;
            if (!academicPassed) {
                grade = "F";
            } else if (percentage >= 85.0) {
                grade = "A+";
            } else if (percentage >= 75.0) {
                grade = "A";
            } else if (percentage >= 65.0) {
                grade = "B";
            } else if (percentage >= 50.0) {
                grade = "C";
            } else {
                grade = "D";
            }

            // FR-07: Attendance
            System.out.println();
            int totalClasses;
            while (true) {
                System.out.print("Enter total classes conducted: ");
                totalClasses = scanner.nextInt();
                if (totalClasses >= 1 && totalClasses <= 300) {
                    break;
                }
                System.out.println("Invalid total classes. Enter a value between 1 and 300.");
            }

            int classesAttended;
            while (true) {
                System.out.print("Enter classes attended: ");
                classesAttended = scanner.nextInt();
                if (classesAttended >= 0 && classesAttended <= totalClasses) {
                    System.out.println("Attendance accepted.");
                    break;
                }
                System.out.println("Invalid attendance. Attended classes cannot exceed " + totalClasses + ".");
            }

            double attendancePercentage = ((double) classesAttended / totalClasses) * 100.0;
            String attendanceStatus = (attendancePercentage >= 75.0) ? "REGULAR" : "SHORTAGE";

            // FR-08: Assignment Score Processing
            System.out.println();
            int totalAssignments;
            while (true) {
                System.out.print("How many assignment scores do you want to enter? ");
                totalAssignments = scanner.nextInt();
                if (totalAssignments >= 1 && totalAssignments <= 10) {
                    break;
                }
                System.out.println("Invalid number of assignments. Enter a value between 1 and 10.");
            }

            int validAssignmentCount = 0;
            int assignmentTotal = 0;

            for (int i = 1; i <= totalAssignments; i++) {
                System.out.print("\nEnter score for assignment " + i + " (0-10, -1 to finish): ");
                int score = scanner.nextInt();

                if (score == -1) {
                    System.out.println("Assignment entry completed early.");
                    break;
                }

                if (score < 0 || score > 10) {
                    System.out.println("Invalid score. Assignment " + i + " skipped.");
                    continue;
                }

                assignmentTotal += score;
                validAssignmentCount++;
                System.out.println("Assignment score accepted.");
            }

            double assignmentAvg = (validAssignmentCount > 0) ? ((double) assignmentTotal / validAssignmentCount) : 0.0;
            boolean assignmentPassed = (validAssignmentCount > 0) && (assignmentAvg >= 5.0);
            String assignmentStatus = assignmentPassed ? "SATISFACTORY" : "NEEDS IMPROVEMENT";

            // FR-09: Scholarship Calculation
            int scholarshipDiscount = 0;
            if (academicPassed && percentage >= 85.0 && attendancePercentage >= 85.0) {
                scholarshipDiscount = 10;
            } else if (academicPassed && percentage >= 75.0 && attendancePercentage >= 75.0) {
                scholarshipDiscount = 5;
            }

            double scholarshipAmount = (baseFee * scholarshipDiscount) / 100.0;
            double finalPayableFee = baseFee - scholarshipAmount;

            // FR-10: Fee Payment
            System.out.println();
            double amountPaid;
            while (true) {
                System.out.printf("Final payable fee: ₹%.2f\n", finalPayableFee);
                System.out.print("Enter amount paid: ");
                amountPaid = scanner.nextDouble();
                if (amountPaid >= 0.0 && amountPaid <= finalPayableFee) {
                    break;
                }
                System.out.println("Invalid amount. Amount paid must be between 0 and final payable fee.");
            }

            double feeBalance = finalPayableFee - amountPaid;
            String feeStatus = (feeBalance == 0.0) ? "PAID" : "PENDING";

            // FR-11: Final Semester Clearance
            boolean finalCleared = academicPassed && (attendancePercentage >= 75.0) && assignmentPassed && (feeBalance == 0.0);
            String semesterClearance = finalCleared ? "CLEARED FOR NEXT SEMESTER" : "ACTION REQUIRED";

            // FR-12 & FR-13: Final Report Output
            System.out.println("\n========================================================");
            System.out.println("                 STUDENT SEMESTER REPORT                ");
            System.out.println("========================================================");
            System.out.printf("Student ID                 : %s\n", studentId);
            System.out.printf("Student Name               : %s\n", fullName);
            System.out.printf("Age                        : %d\n", age);
            System.out.printf("Email                      : %s\n", email);
            System.out.printf("Course                     : %s\n", courseName);
            System.out.printf("Semester                   : %d\n", semester);
            System.out.printf("Career Goal                : %s\n", careerGoal);

            System.out.println("\n---------------- ACADEMIC SUMMARY --------------------");
            System.out.printf("Java Marks                 : %d\n", javaMarks);
            System.out.printf("SQL Marks                  : %d\n", sqlMarks);
            System.out.printf("Web Technology Marks       : %d\n", webTechMarks);
            System.out.printf("Aptitude Marks              : %d\n", aptitudeMarks);
            System.out.printf("Communication Marks        : %d\n", commMarks);
            System.out.printf("Total Marks                : %d/500\n", totalMarks);
            System.out.printf("Percentage                 : %.2f%%\n", percentage);
            System.out.printf("Academic Result            : %s\n", academicResult);
            System.out.printf("Grade                      : %s\n", grade);

            System.out.println("\n---------------- ATTENDANCE SUMMARY ------------------");
            System.out.printf("Classes Conducted          : %d\n", totalClasses);
            System.out.printf("Classes Attended           : %d\n", classesAttended);
            System.out.printf("Attendance Percentage      : %.2f%%\n", attendancePercentage);
            System.out.printf("Attendance Status          : %s\n", attendanceStatus);

            System.out.println("\n---------------- ASSIGNMENT SUMMARY ------------------");
            System.out.printf("Valid Assignments          : %d\n", validAssignmentCount);
            System.out.printf("Assignment Total           : %d\n", assignmentTotal);
            System.out.printf("Assignment Average         : %.2f\n", assignmentAvg);
            System.out.printf("Assignment Status          : %s\n", assignmentStatus);

            System.out.println("\n---------------- FEE SUMMARY -------------------------");
            System.out.printf("Base Semester Fee          : ₹%.2f\n", baseFee);
            System.out.printf("Scholarship Percentage     : %d%%\n", scholarshipDiscount);
            System.out.printf("Scholarship Amount         : ₹%.2f\n", scholarshipAmount);
            System.out.printf("Final Payable Fee          : ₹%.2f\n", finalPayableFee);
            System.out.printf("Amount Paid                : ₹%.2f\n", amountPaid);
            System.out.printf("Fee Balance                : ₹%.2f\n", feeBalance);
            System.out.printf("Fee Status                 : %s\n", feeStatus);

            System.out.println("\n---------------- FINAL STATUS ------------------------");
            System.out.printf("Semester Clearance         : %s\n", semesterClearance);

            // FR-12: Display Failed Conditions
            System.out.println("\n---------------- FAILED CONDITIONS -------------------");
            if (finalCleared) {
                System.out.println("None");
            } else {
                if (javaMarks < 35) {
                    System.out.println("- Java marks are below 35.");
                }
                if (sqlMarks < 35) {
                    System.out.println("- SQL marks are below 35.");
                }
                if (webTechMarks < 35) {
                    System.out.println("- Web Technology marks are below 35.");
                }
                if (aptitudeMarks < 35) {
                    System.out.println("- Aptitude marks are below 35.");
                }
                if (commMarks < 35) {
                    System.out.println("- Communication marks are below 35.");
                }
                if (percentage < 40.0) {
                    System.out.println("- Overall percentage is below 40%.");
                }
                if (attendancePercentage < 75.0) {
                    System.out.println("- Attendance is below 75%.");
                }
                if (validAssignmentCount == 0) {
                    System.out.println("- No valid assignment score was entered.");
                } else if (assignmentAvg < 5.0) {
                    System.out.println("- Assignment average is below 5.00.");
                }
                if (feeBalance > 0.0) {
                    System.out.println("- Semester fee is pending.");
                }
            }

            // FR-13: Display Recommendations
            System.out.println("\n---------------- RECOMMENDATIONS ---------------------");
            if (finalCleared) {
                System.out.println("Maintain the current performance in the next semester.");
            } else {
                if (javaMarks < 35 || sqlMarks < 35 || webTechMarks < 35 || aptitudeMarks < 35 || commMarks < 35) {
                    System.out.println("Revisit the failed subject and complete additional practice.");
                }
                if (percentage < 40.0) {
                    System.out.println("Improve overall academic performance.");
                }
                if (attendancePercentage < 75.0) {
                    System.out.println("Attend classes regularly and clear the attendance shortage.");
                }
                if (!assignmentPassed) {
                    System.out.println("Complete assignments consistently and maintain an average of at least 5.00.");
                }
                if (feeBalance > 0.0) {
                    System.out.println("Pay the pending semester fee before clearance.");
                }
            }
            System.out.println("========================================================");

            // FR-14: Process Another Student
            while (true) {
                System.out.println("\nDo you want to process another student?");
                System.out.println("1. Yes");
                System.out.println("0. No");
                System.out.print("Enter choice: ");
                processAnother = scanner.nextInt();
                if (processAnother == 1 || processAnother == 0) {
                    break;
                }
                System.out.println("Invalid choice. Please enter 1 or 0.");
            }

        } while (processAnother == 1);

        System.out.println("Thank you for using CampusTrack.");
        scanner.close();
    }
}
