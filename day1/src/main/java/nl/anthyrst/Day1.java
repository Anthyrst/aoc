package nl.anthyrst;

import nl.anthyrst.util.InputReader;

public class Day1 {

    static void main() {
        Day1 day1 = new Day1();

        String input = day1.parse("input.txt");

        int result_one = day1.part_one(input);
        System.out.println("Result one: " + result_one);

        int result_two = day1.part_two(input);
        System.out.println("Result two: " + result_two);
    }

    public String parse(String filename) {
        // TXT Read into string,
        String text = InputReader.read(Day1.class, filename);
        return text;
    }
    // Count ints one by one (for i, also increment every number (int) counter (n?)
    // for loop: Every number found, check relevant n, sort by highest
    //calc add top 3

    public int part_one(String input) {
        //split string by space+newline


        //extract Int
        int result = Integer.parseInt(input);

        return result;
    }

    public int part_two(String input) {
        return 43;
    }
}
