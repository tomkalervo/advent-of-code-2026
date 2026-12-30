/**
 * Author: Tom Karlsson
 * Date: 2026-12-29
 *
 * This code is not intended to be used in any other form than to solve advent of code problems.
 */
package problem;
import java.util.stream.Stream;
import java.util.List;

/**
 * Objective:
 * Find the shortest repeating pattern
 *
 * Attackplan:
 * From left to right, find the repeating interval.
 * Keep incrementing the interval until a valid match.
 *
 * Part 2 is solved by concatinating all input strings.
 */

public final class Day04 {

    private static final char UNKNOWN = '?';
    private Day04() {}

    private static int instructions(String barcode) {
        int i = 1;
        while(!valid(barcode, i)) { i++; }
        return i;
    }

    private static boolean valid(String barcode, int i) {
        int j = 0;
        while(j < barcode.length() && barcode.charAt(j) == UNKNOWN) j++;
        while(j < barcode.length()) {
            char instruction = barcode.charAt(j);
            for (int pos = j+i; pos < barcode.length(); pos += i) {
                if (barcode.charAt(pos) == UNKNOWN) continue;
                if (barcode.charAt(pos) != instruction) return false;
            }

            j++;
            while(j < barcode.length() && barcode.charAt(j) == UNKNOWN) j++;
        }

        return true;
    }

    public static String run(Stream<String> in) {
        List<String> barcodes = in.toList();
        int res1 = barcodes.stream().mapToInt(Day04::instructions).sum();
        int res2 = instructions(barcodes.stream().reduce("", (a,b) -> a + b));
        return "Part 1:" + res1 + ", Part 2:" + res2;
    }
}

