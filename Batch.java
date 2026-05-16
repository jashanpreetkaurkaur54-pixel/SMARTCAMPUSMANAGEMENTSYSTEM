import java.util.Scanner;

class Batch
{
    String batchName;

    Student[] students = new Student[100];

    int studentCount = 0;

    Batch(String batchName)
    {
        this.batchName = batchName;
    }

    boolean isDuplicateRoll(int roll)
    {
        for(int i = 0; i < studentCount; i++)
        {
            if(students[i].rollNumber == roll)
            {
                return true;
            }
        }

        return false;
    }

    void addStudent(Scanner sc)
    {
        System.out.print("Enter Roll Number : ");
        int roll = sc.nextInt();
        sc.nextLine();

        if(isDuplicateRoll(roll))
        {
            System.out.println("Duplicate Roll Number Not Allowed.");
            return;
        }

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        int[] marks = new int[6];

        for(int i = 0; i < 6; i++)
        {
            System.out.print("Enter Marks of Subject " + (i + 1) + " : ");
            marks[i] = sc.nextInt();
        }

        Student s = new Student(roll, name, marks);

        students[studentCount] = s;

        studentCount++;

        System.out.println("Student Added Successfully.");
    }

    void displayStudents()
    {
        if(studentCount == 0)
        {
            System.out.println("No Students Found.");
            return;
        }

        for(int i = 0; i < studentCount; i++)
        {
            students[i].displayStudent();
        }
    }

    Student searchStudent(int roll)
    {
        for(int i = 0; i < studentCount; i++)
        {
            if(students[i].rollNumber == roll)
            {
                return students[i];
            }
        }

        return null;
    }

    void updateStudent(int roll, Scanner sc)
    {
        Student s = searchStudent(roll);

        if(s == null)
        {
            System.out.println("Student Not Found.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter New Name : ");
        s.name = sc.nextLine();

        for(int i = 0; i < 6; i++)
        {
            System.out.print("Enter New Marks For Subject " + (i + 1) + " : ");
            s.marks[i] = sc.nextInt();
        }

        s.calculateTotal();
        s.calculateAverage();
        s.calculateGrade();
        s.calculateResult();

        System.out.println("Student Updated Successfully.");
    }

    void deleteStudent(int roll)
    {
        int index = -1;

        for(int i = 0; i < studentCount; i++)
        {
            if(students[i].rollNumber == roll)
            {
                index = i;
                break;
            }
        }

        if(index == -1)
        {
            System.out.println("Student Not Found.");
            return;
        }

        for(int i = index; i < studentCount - 1; i++)
        {
            students[i] = students[i + 1];
        }

        studentCount--;

        System.out.println("Student Deleted Successfully.");
    }

    void batchAnalytics()
    {
        if(studentCount == 0)
        {
            System.out.println("No Students In Batch.");
            return;
        }

        Student topper = students[0];

        double sum = 0;

        int passCount = 0;
        int failCount = 0;

        for(int i = 0; i < studentCount; i++)
        {
            sum = sum + students[i].average;

            if(students[i].average > topper.average)
            {
                topper = students[i];
            }

            if(students[i].isPass)
            {
                passCount++;
            }
            else
            {
                failCount++;
            }
        }

        System.out.println("===== BATCH ANALYTICS =====");

        System.out.println("Topper Name : " + topper.name);
        System.out.println("Topper Average : " + topper.average);

        System.out.println("Batch Average : " + (sum / studentCount));

        System.out.println("Pass Students : " + passCount);
        System.out.println("Fail Students : " + failCount);
    }
}