
// Create and iterate a HashMap 
import java.util.HashMap;
import java.util.Map;

public class HashMapIterator 
{
    public static void main(String[] args) 
    {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Bhushan");
        map.put(2, "Chandu");
        map.put(3, "Pawan");
        for (Map.Entry<Integer, String> entry : map.entrySet()) 
        {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}