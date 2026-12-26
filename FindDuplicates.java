import java.util.*;
public class FindDuplicates {
    public static void main(String[]args)
    {
        int[] arr={1,2,1,3,4,5};
        Set<Integer>  set = new HashSet<>();

        for(int num:arr)
        {
            if(!set.add(num))
            {
                System.out.println(num);
            }
        }
    }

    
}
