package homeworks;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {

        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "C:\\Users\\Admin\\IdeaProjects\\Javacore\\src\\homeworks\\sample.txt";

        try {
            String text = analyzer.readFile(path);
            System.out.println(text);

            int words = analyzer.countWords(path);
            System.out.println("Total words: " + words);

            int characters = analyzer.countCharacters(path);
            System.out.println("Total characters: " + characters);

            int lines = analyzer.countLines(path);
            System.out.println("Total lines: " + lines);

            int occurrences = analyzer.countWordOccurrences(path, "java");
            System.out.println("Word 'java' occurrences: " + occurrences);

            String longestWord = analyzer.findLongestWord(path);
            System.out.println("Longest word: " + longestWord);

            int characterCount = analyzer.countCharacter(path, 'a');
            System.out.println("Character 'a' count: " + characterCount);

            String longestLine = analyzer.findLongestLine(path);
            System.out.println("Longest line: " + longestLine);

            int  Sentences = analyzer.countSentences(path);
            System.out.println("Sentences: " + Sentences);



            String result = analyzer.replaceWord("C:\\Users\\Admin\\IdeaProjects\\Javacore\\src\\homeworks\\sample.txt", "Java", "Python");
            System.out.println(result);

            analyzer.writeAnalysisToFile("C:\\Users\\Admin\\IdeaProjects\\Javacore\\src\\homeworks\\sample.txt", "report.txt");
            System.out.println("Analysis report successfully created!");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

    }
}