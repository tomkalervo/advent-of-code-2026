/**
 * Author: Tom Karlsson
 * Date: 2026-12-28
 *
 * This code is not intended to be used in any other form than to solve advent of code problems.
 */

package problem;
import java.util.stream.Stream;
import java.util.Comparator;
import java.util.Arrays;

/**
 * This solution utilizes streams to iterate the array of gizmos.
 * Code should be self-explanatory, only exception being the sorting which needed to be in descending order.
 */

public final class Day01 {
    private final static int THREE = 3;
    private final int[] occurrences;
    private final int[] gizmos;
    private final int[] sorted;
    private long product = 1;

    private Day01 (int maxValue, int[] gizmos) {
        this.occurrences = new int[maxValue+1];
        this.gizmos = gizmos;
        this.sorted = new int[THREE];
    }

    private static Day01 of(int[] gizmos) {
        int maxValue = Arrays.stream(gizmos).reduce(0, (max, x) -> max = x > max ? x : max);
        return new Day01(maxValue, gizmos);
    }

    private Day01 countOccurrences() {
        Arrays.stream(gizmos).forEach(v -> occurrences[v]++);
        return this;
    }

    private Day01 sort(boolean descending) {
        int[] sortedByOccurrence = Arrays.stream(gizmos)
            .distinct()
            .boxed()
            .sorted(comperator(descending))
            .mapToInt(Integer::intValue)
            .toArray();

        for (int i = 0; i < THREE; i++) {
            sorted[i] = sortedByOccurrence[i];
        }

        return this;
    }

    private Day01 product() {
        for (int v : sorted) {
            product *= v;
        }
        return this;
    }

    private String result() {
        return Long.toString(product);
    }

    public static String run(Stream<String> in) {
        System.out.println("Day 01");
        int[] gizmos = in.mapToInt(Integer::parseInt).toArray();
        return "Part A: " + Day01.of(gizmos).countOccurrences().sort(true).product().result()
            + ", Part B: " + Day01.of(gizmos).countOccurrences().sort(false).product().result();
    }

    private Comparator<Integer> comperator(boolean descending) {
       return Comparator.comparingInt(i -> descending? -occurrences[i] : occurrences[i]);
    }

}
