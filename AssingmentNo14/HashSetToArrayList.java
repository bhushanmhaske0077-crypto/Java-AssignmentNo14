// Convert HashSet to ArrayList
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class HashSetToArrayList 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();

        System.out.println("Enter the size hashset :");
        int n = sc.nextInt();
        System.out.println("Enter HashSet elements :");
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }
        System.out.println("ArrayList Print : ");
        ArrayList<Integer> arr = new ArrayList<>(set);
        for (Integer i : arr) {
            System.out.println(i);
        }

    }
}
