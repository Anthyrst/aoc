package nl.anthyrst;
import nl.anthyrst.util.InputReader;
import java.util.*;

public class Day1 {

    static void main() {
        Day1 day1 = new Day1();

        List<Integer> input = day1.parse("input.txt");

        int result_one = day1.part_one(input);
        System.out.println("Result one: " + result_one);

        int result_two = day1.part_two(input);
        System.out.println("Result two: " + result_two);
    }

    public List<Integer> parse(String filename) {
        // TXT Read into string,
        String text = InputReader.read(Day1.class, filename);
        return new ArrayList<>(text.lines().map(s -> Integer.parseInt(s)).toList());
    }

    public int getSortedPosition (List<Integer> input, int position, boolean highToLow){

        Collections.sort(input);

        Collections.reverse(input);

        //create map to keep track of counts of ints
        Map<Integer, List<Integer>> map = new HashMap<Integer, List<Integer>>();
        //loop through all integers inside input
        for (Integer num : input) {

            //if not exist, add & continue
            if(!map.containsKey(num))
            {
                map.put(num, new ArrayList<>());
            }
            //if does exist, simply add
            map.get(num).add(num);
        }

        ArrayList<Map.Entry<Integer, List<Integer>>> mapEntries = new ArrayList<>(map.entrySet());

        if (highToLow)
            mapEntries.sort((a,b) -> Integer.compare(b.getValue().size(), a.getValue().size()));
        else
            mapEntries.sort((a,b) -> Integer.compare(a.getValue().size(), b.getValue().size()));
        return mapEntries.get(position).getKey();
    }

    public int part_one(List<Integer> input) {

        int answer = 1;
        int maxPositions = 3;
        for (int position = 0; position < maxPositions ; position++) {
            int value = getSortedPosition(input, position, true);
            answer = answer*value;
        }

        System.out.println(answer);
        return answer;
    }

    public int part_two(List<Integer> input) {

        int answerTwo = 1;
        int maxPositions = 3;
        for (int position = 0; position < maxPositions ; position++) {
            int value = getSortedPosition(input, position, false);
            answerTwo = answerTwo*value;
        }

        System.out.println(answerTwo);
        return answerTwo;
    }
}
