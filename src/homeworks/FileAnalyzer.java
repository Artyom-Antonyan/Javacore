package homeworks;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        return Files.readString(Path.of(path));
    }

    public int countWords(String path) throws IOException {

        String text = readFile(path);

        String[] words = text.split("\\s+");

        int count = 0;

        for (int i = 0; i < words.length; i++) {

            String word = words[i].replaceAll("[^a-zA-Z0-9]", "");

            if (!word.isEmpty()) {
                count++;
            }
        }

        return count;
    }
    public int countCharacters(String path) throws IOException {
        String text = readFile(path);

        return text.length();
    }

    public int countLines(String path) throws IOException {
        String text = readFile(path);

        if (text.isEmpty()) {
            return 0;
        }

        String[] lines = text.split("\n", -1);

        if (lines[lines.length - 1].isEmpty()) {
            return lines.length - 1;
        }

        return lines.length;
    }

    public int countWordOccurrences(String path, String word)  throws IOException {
        String text = readFile(path);

        String[] words = text.split("\\s+");

        int count = 0;

        for (int i = 0; i < words.length; i++) {

            String currentWord = words[i].replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");

            if (currentWord.equalsIgnoreCase(word)) {
                count++;
            }
        }

        return count;
    }


        public String findLongestWord(String path) throws IOException {

            String text = readFile(path);

            String[] words = text.split("\\s+");

            String longestWord = "";

            for (int i = 0; i < words.length; i++) {

                String word = words[i].replaceAll("[^\\p{L}\\p{N}]", "");

                if (word.length() > longestWord.length()) {
                    longestWord = word;
                }
            }

            return longestWord;
        }


    public int countCharacter(String path, char c) throws IOException {

        String text = readFile(path);

        int count = 0;

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) == c) {
                count++;
            }
        }

        return count;
    }
    public String findLongestLine(String path) throws IOException {

        String text = readFile(path);

        String[] lines = text.split("\\R");

        String longestLine = "";

        for (int i = 0; i < lines.length; i++) {

            if (lines[i].length() > longestLine.length()) {
                longestLine = lines[i];
            }
        }

        return longestLine;
    }


    public int countSentences(String path) throws IOException {
        String text = readFile(path);

        if (text.isEmpty()) {
            return 0;
        }

        String[] sentences = text.trim().split("[.!?]+");

        return sentences.length;
    }

    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        String text = readFile(path);

        return text.replaceAll("\\b" + Pattern.quote(oldWord) + "\\b",
                Matcher.quoteReplacement(newWord));
    }


    public void writeAnalysisToFile(String path, String outputPath) throws IOException {

        int words = countWords(path);
        int characters = countCharacters(path);
        int lines = countLines(path);

        String longestWord = findLongestWord(path);
        String longestLine = findLongestLine(path);

        try (FileWriter writer = new FileWriter(outputPath)) {

            writer.write("File Analysis Report\n\n");

            writer.write("Total words: " + words + "\n");
            writer.write("Total characters: " + characters + "\n");
            writer.write("Total lines: " + lines + "\n");

            writer.write("Longest word: " + longestWord + "\n");
            writer.write("Longest line: " + longestLine + "\n");
        }
    }

}


