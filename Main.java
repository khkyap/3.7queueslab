import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Main
{
    public static void main(String[] args)
    {
        Queue q = null;
        try{
            q = parseToQueue("customers.dat");
        }catch(IOException e)
        {
            System.out.println("Error finding or reading file.");
            System.exit(-1);
        }

        int totalWaitTime = 0;
        int nextAvailTimeA= 0;
        int nextAvailTimeB= 0;

        //dequeue each customer and calculate his wait-time.
        //while there are still customers in the queue
        while (!q.isEmpty())
        {

            CustomerRecord c = (CustomerRecord) q.dequeue();
            int arrival = c.getArrivalTime();
            int help = c.getHelpTime();
            int waitTime = 0;
            if(nextAvailTimeA <= nextAvailTimeB)
            {

                //calculate wait time for this customer
                //calculate the nextAvailTimeB
                //keep in mind that in some cases, the customer may arrive AFTER the nextAvailTime
                int start = Math.max(arrival, nextAvailTimeA);
                waitTime = start - arrival;
                nextAvailTimeA = start + help;

            }
            else // if nextAvailTimeB < nextAvailTimeA
            {

                int start = Math.max(arrival, nextAvailTimeB);
                waitTime = start - arrival;
                nextAvailTimeB = start + help;
                //calculate wait time for this customer
                //calculate the nextAvailTimeA
                //keep in mind that in some cases, the customer may arrive AFTER the nextAvailTime
            }

            totalWaitTime += waitTime;
        }
        System.out.println(totalWaitTime);
    }

    public static Queue parseToQueue(String fileName) throws NumberFormatException,
            IOException
    {
        Queue queue = new CustomerQueue();
        File file = new File(fileName);
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        String[] splitRecord;
        while ((line = br.readLine()) != null)
        {
            splitRecord = line.split(" ");
            queue.enqueue(new CustomerRecord(Integer.parseInt(splitRecord[0]),
                    Integer.parseInt(splitRecord[1])));
        }
        br.close();
        return queue;
    }
}