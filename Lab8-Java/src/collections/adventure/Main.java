package collections.adventure;

import common.DataFiles;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Path board = args.length == 0 ? DataFiles.find("AdventureGameLocationData.csv") : Path.of(args[0]);
        new AdventureGame(board).play(new Scanner(System.in), System.out);
    }
}
