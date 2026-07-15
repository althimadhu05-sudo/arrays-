public class Main
{
    public static void main(String[] args)
    {
        int array[] = {5, 7, 2, 6, 1, 8};

        int max = array[0];
        int min = array[0];
        for (int i = 0; i < array.length; i++)
        {
            if (array[i] > max)
            {
                max = array[i];
            }

            if (array[i] < min)
            {
                min = array[i];
            }
        }

        int evenCount = 0;
        int oddCount = 0;
        for (int i = 0; i < array.length; i++)
        {
            if (array[i] % 2 == 0)
            {
                evenCount++;
            }
            else
            {
                oddCount++;
            }
        }

        System.out.println("Even Count = " + evenCount);
        System.out.println("Odd Count = " + oddCount);
        System.out.println("Maximum Number = " + max);
        System.out.println("Minimum Number = " + min);
    }
}