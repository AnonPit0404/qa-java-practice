import java.util.ArrayList;
import java.util.List;

public class TestGearGames {

int[] compressNumbers(int[] nums){
    List<Integer>result = new ArrayList<>();
    result.add(nums[0]);

    for(int i=1; i< nums.length; i++){
        if(nums[i] != nums[i-1]){
result.add(nums[i]);
        }
    }

    return result.stream().mapToInt(i -> i).toArray();



}
}
