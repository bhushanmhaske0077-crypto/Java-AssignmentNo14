
// Union and Intersection using Set 
import java.util.HashSet;

public class UnionIntersection 
{
    public static void main(String[] args) 
    {
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(11);
        set1.add(12);
        set1.add(13);
        HashSet<Integer> set2 = new HashSet<>();
        set2.add(11);
        set2.add(13);
        set2.add(41);
        HashSet<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union: " + union);
        HashSet<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);
    }
}