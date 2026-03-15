package ro.ces.duplicationdemo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lrg.dude.duplication.CodeFragment;
import lrg.dude.duplication.Duplication;
import lrg.dude.duplication.Entity;
import lrg.dude.duplication.IdenticalCompareStrategy;
import lrg.dude.duplication.Parameters;
import lrg.dude.duplication.Processor;
import lrg.dude.duplication.SourceFile;

public class DudeBatchRunner {
    public static void main(String[] args) throws IOException {
        Path sourceRoot = args.length > 0 ? Paths.get(args[0]) : Paths.get("src");
        int limit = args.length > 1 ? Integer.parseInt(args[1]) : 20;

        if (!Files.isDirectory(sourceRoot)) {
            throw new IllegalArgumentException("Source root not found: " + sourceRoot.toAbsolutePath());
        }

        List<Path> javaFiles;
        try (Stream<Path> stream = Files.walk(sourceRoot)) {
            javaFiles = stream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".java"))
                    .sorted()
                    .collect(Collectors.toList());
        }

        if (javaFiles.isEmpty()) {
            throw new IllegalStateException("No .java files found under " + sourceRoot.toAbsolutePath());
        }

        List<Entity> entities = new ArrayList<>();
        for (Path file : javaFiles) {
            String name = sourceRoot.relativize(file).toString().replace('\\', '/');
            entities.add(new SourceFile(file.toFile(), name));
        }

        Processor processor = new Processor(
                entities.toArray(new Entity[0]),
                (lrg.common.utils.ProgressObserver) null,
                new IdenticalCompareStrategy());
        processor.setParams(new Parameters(6, 2, 3, false));
        processor.run();

        Duplication[] results = processor.getSearchResults();
        if (results == null || results.length == 0) {
            System.out.println("No duplications detected by DUDE.");
            return;
        }

        List<Duplication> sorted = Stream.of(results)
                .filter(dup -> !dup.isSelfDuplication())
                .sorted(Comparator.comparingLong(Duplication::copiedLength).reversed())
                .collect(Collectors.toList());

        Set<String> seenPairs = new HashSet<>();
        int printed = 0;
        System.out.println("DUDE duplications (top " + limit + "):");
        for (Duplication duplication : sorted) {
            if (printed >= limit) {
                break;
            }

            CodeFragment left = duplication.getReferenceCode();
            CodeFragment right = duplication.getDuplicateCode();
            String pairKey = normalizedPairKey(left, right);
            if (!seenPairs.add(pairKey)) {
                continue;
            }

            printed++;
            System.out.println("#" + printed + " copiedLines=" + duplication.copiedLength()
                    + " realLength=" + duplication.realLength() + " type=" + duplication.getType());
            System.out.println("  A: " + fragmentToString(left));
            System.out.println("  B: " + fragmentToString(right));
        }

        if (printed == 0) {
            System.out.println("No non-self unique duplications after filtering mirrored pairs.");
        }
    }

    private static String normalizedPairKey(CodeFragment left, CodeFragment right) {
        String a = fragmentToString(left);
        String b = fragmentToString(right);
        return a.compareTo(b) <= 0 ? a + "||" + b : b + "||" + a;
    }

    private static String fragmentToString(CodeFragment fragment) {
        return fragment.getEntityName() + ":" + fragment.getBeginLine() + "-" + fragment.getEndLine();
    }
}