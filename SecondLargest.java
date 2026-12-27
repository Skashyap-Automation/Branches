

class SecondLargest
{
    public static void main(String[]args)
    {
        int arr[] = {10, 20, 4, 45, 99};
        int Largest = Integer.MIN_VALUE;
        int SecondLargest = Integer.MIN_VALUE;

        for(int num:arr)
        {
            if(num>Largest)
            {
                SecondLargest = Largest;
                Largest = num;
            }
            else if(num>SecondLargest && num!=Largest)
            {
                SecondLargest = num;
            }
            
        }
        System.out.print(SecondLargest);
    }
}