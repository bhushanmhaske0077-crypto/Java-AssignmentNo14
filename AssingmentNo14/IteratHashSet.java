//iterate HashSet using for-each loop 
import java.util.Scanner;
import java.util.HashSet;
public class IteratHashSet
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();

        System.out.println("Enter the size hashset :");
        int n= sc.nextInt();
        System.out.println("Enter HashSet elements :");
        for (int i = 0; i < n; i++) 
        {
            set.add(sc.nextInt());
        }

        System.out.println("Hashset Print :");
        for (Integer no : set) 
        {
            System.out.println(no);
        }

    }
}