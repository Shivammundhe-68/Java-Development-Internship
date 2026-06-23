import java.io.*;

public class FileProcessor {

    public static void main(String[] args) {

        String inputFile = "input.txt";
        String outputFile = "output.txt";

        int wordCount = 0;
        int lineCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;
                String[] words = line.split("\\s+");
                wordCount += words.length;
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            writer.write("Number of Lines: " + lineCount);
            writer.newLine();
            writer.write("Number of Words: " + wordCount);

            writer.close();

            System.out.println("Data processed successfully.");
            System.out.println("Results written to output.txt");

        } catch (FileNotFoundException e) {
            System.out.println("Input file not found.");
        } catch (IOException e) {
            System.out.println("An error occurred while processing the file.");
        }
    }
}