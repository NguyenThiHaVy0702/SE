package a1_2301040204;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Engine {
    private final List<Doc> docs = new ArrayList<>();

    public int loadDocs(String dirname) {
        if (dirname == null) {
            throw new NullPointerException("Directory path must not be null");
        }
        Path dirPath = Paths.get(dirname);
        if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
            System.err.printf("Invalid directory '%s'%n", dirname);
            return 0;
        }

        File[] textFiles = dirPath.toFile().listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return name.toLowerCase().endsWith(".txt");
            }
        });


        if (textFiles == null || textFiles.length == 0) {
            System.out.println("No text files found in: " + dirname);
            return 0;
        }

        int loadedCount = 0;
        for (File file : textFiles) {
            loadedCount += loadFile(file);
        }
        return loadedCount;
    }

    private int loadFile(File file) {
        try {
            byte[] bytes = Files.readAllBytes(file.toPath());
            String content = new String(bytes, StandardCharsets.UTF_8);
            docs.add(new Doc(content));
            return 1;
        } catch (IOException e) {
            System.err.println("Failed to read file: " + file.getName());
            return 0;
        }
    }

    public Doc[] getDocs() {
        return docs.toArray(new Doc[0]);
    }

    public List<Result> search(Query q) {
        if (q == null) {
            throw new NullPointerException("Query is null");
        }

        List<Result> results = new ArrayList<>();
        for (Doc d : getDocs()) {
            List<Match> matches = q.matchAgainst(d);
            if (!matches.isEmpty()) {
                results.add(new Result(d, matches));
            }
        }

        Collections.sort(results);
        return results;
    }
    public String htmlResult(List<Result> results) {
        if (results == null) {
            throw new NullPointerException("Results list is null");
        }
        if (results.isEmpty()) {
            return "";
        }

        StringBuilder htmlBuilder = new StringBuilder(results.size() *64);
        for (Result result : results) {
            htmlBuilder.append(result.htmlHighlight());
        }
        return htmlBuilder.toString();
    }


}
