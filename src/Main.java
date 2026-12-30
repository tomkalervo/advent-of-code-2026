import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import problem.*;

public class Main {

    private final static String USAGE = "Usage: java main day input-file-path";

    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println(USAGE);
            System.exit(1);
        }

        int day = Integer.parseInt(args[0]);
        Path filePath = Path.of(args[1]);
        System.out.println("Run day %d with input: %s".formatted(day, filePath));

        try (Stream<String> in = Files.lines(filePath)) {
            String result = run(day, in);
            System.out.println(result);
        } catch(IOException e) {
            throw e;
        }
    }

    private static String run(int day, Stream<String> in) {
        return switch (day) {
            case 1 -> Day01.run(in);
            case 2 -> Day02.run(in);
            case 3 -> Day03.run(in);
            case 4 -> Day04.run(in);
            default -> "No match for %d".formatted(day);
        };
    }


}
