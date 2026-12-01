import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day1_26 {

    Map<Integer, Integer> numberMap = new HashMap<>();
    List<Integer> returnList = new ArrayList<>();


    public int determineHigh3(int[] idNumbers) {

        for (int id : idNumbers) {
            if (numberMap.isEmpty()) {
                numberMap.put(id, 1);
            }

            numberMap.merge(id, 1, Integer::sum);
        }

        returnList = numberMap.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()).limit(3).map(Map.Entry::getKey).toList();

        return returnList.stream().reduce(1, (a, b) -> a * b);

    }

    public int determineLow3(int[] idNumbers) {

        for (int id : idNumbers) {
            if (numberMap.isEmpty()) {
                numberMap.put(id, 1);
            }

            numberMap.merge(id, 1, Integer::sum);
        }

        returnList = numberMap.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue()).limit(3).map(Map.Entry::getKey).toList();

        return returnList.stream().reduce(1, (a, b) -> a * b);

    }


}
