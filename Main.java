// ======================= MAIN CLASS =======================

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Campus campus = new Campus();

        int choice;

        do
        {
            System.out.println("\n===== SMART CAMPUS MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Batch");
            System.out.println("2. Display Batches");
            System.out.println("3. Add Student To Batch");
            System.out.println("4. Display Students Of Batch");
            System.out.println("5. Search Student");
            System.out.println("6. Update Student");
            System.out.println("7. Delete Student");
            System.out.println("8. Batch Analytics");
            System.out.println("9. Campus Analytics");
            System.out.println("10. Exit");

            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:

             System.out.print("Enter Batch Name : ");
            String batchName = sc.nextLine();

                 campus.addBatch(batchName);

                    break;

                case 2:

                    campus.displayBatches();

                    break;

                case 3:

                    System.out.print("Enter Batch Name : ");
                    String batchForStudent = sc.nextLine();

                    Batch b1 = campus.searchBatch(batchForStudent);

                    if(b1 == null)
                    {
                        System.out.println("Batch Not Found.");
                    }
                    else
                    {
                        b1.addStudent(sc);
                    }

                    break;

                case 4:

                    System.out.print("Enter Batch Name : ");
                    String batchDisplay = sc.nextLine();

                    Batch b2 = campus.searchBatch(batchDisplay);

                    if(b2 == null)
                    {
                        System.out.println("Batch Not Found.");
                    }
                    else
                    {
                        b2.displayStudents();
                    }

                    break;

                case 5:

                    System.out.print("Enter Batch Name : ");
                    String batchSearch = sc.nextLine();

                    Batch b3 = campus.searchBatch(batchSearch);

                    if(b3 == null)
                    {
                        System.out.println("Batch Not Found.");
                    }
                    else
                    {
                        System.out.print("Enter Roll Number : ");
                        int roll = sc.nextInt();

                        Student s = b3.searchStudent(roll);

                        if(s == null)
                        {
                            System.out.println("Student Not Found.");
                        }
                        else
                        {
                            s.displayStudent();
                        }
                    }

                    break;

                case 6:

                    System.out.print("Enter Batch Name : ");
                    String batchUpdate = sc.nextLine();

                    Batch b4 = campus.searchBatch(batchUpdate);

                    if(b4 == null)
                    {
                        System.out.println("Batch Not Found.");
                    }
                    else
                    {
                        System.out.print("Enter Roll Number : ");
                        int roll = sc.nextInt();

                        b4.updateStudent(roll, sc);
                    }

                    break;

                case 7:

                    System.out.print("Enter Batch Name : ");
                    String batchDelete = sc.nextLine();

                    Batch b5 = campus.searchBatch(batchDelete);

                    if(b5 == null)
                    {
                        System.out.println("Batch Not Found.");
                    }
                    else
                    {
                        System.out.print("Enter Roll Number : ");
                        int roll = sc.nextInt();

                        b5.deleteStudent(roll);
                    }

                    break;

                case 8:

                    System.out.print("Enter Batch Name : ");
                    String analyticsBatch = sc.nextLine();

                    Batch b6 = campus.searchBatch(analyticsBatch);

                    if(b6 == null)
                    {
                        System.out.println("Batch Not Found.");
                    }
                    else
                    {
                        b6.batchAnalytics();
                    }

                    break;

                case 9:

                    campus.campusAnalytics();

                    break;

                case 10:

                    System.out.println("Exiting Program...");

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while(choice != 10);

        sc.close();
    }
}