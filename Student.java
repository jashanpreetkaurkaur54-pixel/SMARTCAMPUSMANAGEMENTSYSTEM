class Student
{
    int rollNumber;
    String name;

    int[] marks = new int[6];

    int total;
    double average;
    char grade;
    boolean isPass;

    Student(int rollNumber, String name, int[] marks)
    {
        this.rollNumber = rollNumber;
        this.name = name;

        for(int i = 0; i < 6; i++)
        {
            this.marks[i] = marks[i];
        }

        calculateTotal();
        calculateAverage();
        calculateGrade();
        calculateResult();
    }

    void calculateTotal()
    {
        total = 0;

        for(int i = 0; i < 6; i++)
        {
            total = total + marks[i];
        }
    }

    void calculateAverage()
    {
        average = total / 6.0;
    }

    void calculateGrade()
    {
        if(average >= 90)
        {
            grade = 'A';
        }
        else if(average >= 75)
        {
            grade = 'B';
        }
        else if(average >= 60)
        {
            grade = 'C';
        }
        else if(average >= 40)
        {
            grade = 'D';
        }
        else
        {
            grade = 'F';
        }
    }

    void calculateResult()
    {
        if(average >= 40)
        {
            isPass = true;
        }
        else
        {
            isPass = false;
        }
    }

    void displayStudent()
    {
        System.out.println("--------------------------------");
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name : " + name);

        for(int i = 0; i < 6; i++)
        {
            System.out.println("Subject " + (i + 1) + " Marks : " + marks[i]);
        }

        System.out.println("Total : " + total);
        System.out.println("Average : " + average);
        System.out.println("Grade : " + grade);

        if(isPass)
        {
            System.out.println("Result : PASS");
        }
        else
        {
            System.out.println("Result : FAIL");
        }
    }
}