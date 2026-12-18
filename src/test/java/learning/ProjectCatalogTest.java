package learning;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ProjectCatalogTest {
    private static final Path SOURCES = Path.of("src", "main", "java");
    private static final Pattern LINK = Pattern.compile("\\[[^\\]]+\\]\\(([^)]+)\\)");

    private List<Path> runnableSources() throws IOException {
        try (Stream<Path> files = Files.walk(SOURCES)) {
            List<Path> javaFiles = files.filter(path -> path.toString().endsWith(".java")).sorted().toList();
            java.util.ArrayList<Path> runnable = new java.util.ArrayList<>();
            for (Path file : javaFiles) {
                if (Files.readString(file).contains("public static void main(")) {
                    runnable.add(file);
                }
            }
            return runnable;
        }
    }

    @TestFactory
    List<DynamicTest> everyExampleRuns() throws IOException {
        return runnableSources().stream().map(source -> {
            String relative = SOURCES.relativize(source).toString();
            String className = relative.substring(0, relative.length() - ".java".length())
                    .replace(File.separatorChar, '.');
            return DynamicTest.dynamicTest(className, () ->
                    Class.forName(className).getMethod("main", String[].class).invoke(null, (Object) new String[0]));
        }).toList();
    }

    @Test
    void roadmapCoversAllSixteenPackagesAndFiftyNinePrograms() throws IOException {
        List<Path> runnable = runnableSources();
        assertEquals(59, runnable.size(), "One program is required per screenshot leaf subtopic");
        assertEquals(16, runnable.stream().map(Path::getParent).distinct().count());

        String roadmap = Files.readString(Path.of("README.md"));
        Set<Path> documentedSources = new HashSet<>();
        List<Path> guides;
        try (Stream<Path> files = Files.walk(Path.of("docs"))) {
            guides = files.filter(path -> path.getFileName().toString().equals("README.md")).toList();
        }
        assertEquals(59, guides.size());
        for (Path guide : guides) {
            String link = guide.toString().replace(File.separatorChar, '/');
            assertTrue(roadmap.contains("(" + link + ")"), "Missing roadmap link: " + guide);
            String content = Files.readString(guide);
            assertTrue(content.contains("## Problem"), "Missing problem statement: " + guide);
            assertTrue(content.contains("## Approach"), "Missing approach: " + guide);
            assertTrue(content.contains("**Complexity:**"), "Missing complexity: " + guide);
            Matcher matcher = LINK.matcher(content);
            while (matcher.find()) {
                Path target = resolve(guide, matcher.group(1));
                assertTrue(Files.exists(target), "Broken link in " + guide + ": " + target);
                if (target.toString().endsWith(".java")) {
                    assertTrue(documentedSources.add(target), "Duplicate program guide: " + target);
                }
            }
        }
        assertEquals(runnable.stream().map(Path::normalize).collect(java.util.stream.Collectors.toSet()),
                documentedSources);
        Matcher matcher = LINK.matcher(roadmap);
        while (matcher.find()) {
            assertTrue(Files.exists(resolve(Path.of("README.md"), matcher.group(1))),
                    "Broken roadmap link: " + matcher.group(1));
        }
    }

    private Path resolve(Path markdown, String link) {
        Path parent = markdown.getParent();
        return (parent == null ? Path.of("") : parent)
                .resolve(link.replace('/', File.separatorChar)).normalize();
    }
}
