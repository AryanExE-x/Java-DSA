package GFG.HASHMAPS_01;
import java.util.HashSet;
public class countDistinctElements {
    public static int countDistinctEl(int[] arr){
        HashSet<Integer> set = new HashSet<>();
        for(int el : arr){
            set.add(el);
        }
        return set.size();
    }           
}
