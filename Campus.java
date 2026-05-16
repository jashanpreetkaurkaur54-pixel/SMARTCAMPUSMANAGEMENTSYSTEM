// ======================= CAMPUS CLASS =======================

class Campus
{
    Batch[] batches = new Batch[20];

    int batchCount = 0;

    boolean isDuplicateBatch(String name)
    {
        for(int i = 0; i < batchCount; i++)
        {
            if(batches[i].batchName.equalsIgnoreCase(name))
            {
                return true;
            }
        }

        return false;
    }

    void addBatch(String name)
    {
        if(name.trim().isEmpty())
        {
            System.out.println("Batch Name Cannot Be Empty.");
            return;
        }

        if(isDuplicateBatch(name))
        {
            System.out.println("Duplicate Batch Name Not Allowed.");
            return;
        }

        Batch b = new Batch(name);

        batches[batchCount] = b;

        batchCount++;

        System.out.println("Batch Added Successfully.");
    }

    void displayBatches()
    {
        if(batchCount == 0)
        {
            System.out.println("No Batches Available.");
            return;
        }

        System.out.println("===== ALL BATCHES =====");

        for(int i = 0; i < batchCount; i++)
        {
            System.out.println((i + 1) + ". " + batches[i].batchName);
        }
    }

    Batch searchBatch(String name)
    {
        for(int i = 0; i < batchCount; i++)
        {
            if(batches[i].batchName.equalsIgnoreCase(name))
            {
                return batches[i];
            }
        }

        return null;
    }

    void campusAnalytics()
    {
        if(batchCount == 0)
        {
            System.out.println("No Batches Available.");
            return;
        }

        Student overallTopper = null;

        String topperBatch = "";

        int totalStudents = 0;

        Batch bestBatch = null;

        double bestAverage = 0;

        for(int i = 0; i < batchCount; i++)
        {
            Batch currentBatch = batches[i];

            double batchSum = 0;

            totalStudents += currentBatch.studentCount;

            for(int j = 0; j < currentBatch.studentCount; j++)
            {
                Student s = currentBatch.students[j];

                batchSum += s.average;

                if(overallTopper == null || s.average > overallTopper.average)
                {
                    overallTopper = s;
                    topperBatch = currentBatch.batchName;
                }
            }

            if(currentBatch.studentCount > 0)
            {
                double batchAverage = batchSum / currentBatch.studentCount;

                if(batchAverage > bestAverage)
                {
                    bestAverage = batchAverage;
                    bestBatch = currentBatch;
                }
            }
        }

        System.out.println("===== CAMPUS ANALYTICS =====");

        if(overallTopper != null)
        {
            System.out.println("Overall Topper : " + overallTopper.name);
            System.out.println("Topper Batch   : " + topperBatch);
            System.out.println("Topper Average : " + overallTopper.average);
        }

        if(bestBatch != null)
        {
            System.out.println("Best Batch : " + bestBatch.batchName);
            System.out.println("Best Batch Average : " + bestAverage);
        }

        System.out.println("Total Students In Campus : " + totalStudents);
    }
}