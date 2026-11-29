import java.io.File;
import java.util.*;
public class Exercise21_03KeywordCount {
    public static void main(String[] args) throws Exception {
        if (args.length != 1){
            System.out.println("Usage: java Exercise21_03 SourceFile.java");
            System.exit(1);
        }
        File file = new File(args[0]);
        if (!file.exists()) {
            System.out.println("File " + args[0] + " does not exist");
            System.exit(2);
        }

        System.out.println("The number of keywords in " + args[0] + " is " + countKeywords(file));
    }

    public static int countKeywords(File file) throws Exception {
        String[] keywordString = {"abstract", "assert", "boolean", "break", "byte",
                "case", "catch", "char", "class", "const", "continue", "default", "do",
                "double", "else", "enum", "extends", "for", "final", "finally", "float",
                "goto", "if", "implements", "import", "instanceof", "int", "interface",
                "long", "native", "new", "package", "private", "protected", "public",
                "return", "short", "static", "strictfp", "super", "switch", "synchronized",
                "this", "throw", "throws", "transient", "try", "void", "volatile", "while",
                "true", "false", "null"};

        Set<String> keywordSet = new HashSet<>(Arrays.asList(keywordString));

        StringBuilder code = new StringBuilder();
        try (Scanner input = new Scanner(file)) {
            while (input.hasNextLine()) {
                code.append(input.nextLine()).append("\n");
            }
        }

        String cleaned = code.toString()
                .replaceAll("\"(\\\\.|[^\"\\\\])*\"", " ")
                .replaceAll("/\\*[\\s\\S]*?\\*/", " ")
                .replaceAll("//.*", " ");
        int count = 0;
        for (String word : cleaned.split("[^a-zA-Z_]+")) {
            if (keywordSet.contains(word)) {
                count++;
            }
        }
        return count;
    }
}
