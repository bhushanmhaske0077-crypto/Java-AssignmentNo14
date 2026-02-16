//Check if HashSet contains an element 
import java.util.HashSet;
import java.util.Scanner;

public class CheckHashSet {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        boolean flag =false;
         System.out.println("Enter the size hashset :");
        int n = sc.nextInt();
        System.out.println("Enter HashSet elements :");
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }
        
        System.out.println("Search number : ");
        int key = sc.nextInt();
        for (Integer s : set) {
            
            if(key==s)
             flag = true;
        }

              System.out.println((flag)?"Number are Available ":"Number are Not Available ");
        
    }
    
}
