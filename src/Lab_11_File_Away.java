import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class Lab_11_File_Away {

    public static void main(String[] args) throws FileNotFoundException {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Scanner in = new Scanner(selectedFile);

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            while (in.hasNextLine())
            {
                String line = in.nextLine();
                lineCount++;
                charCount += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty())
                {
                    String[] words = trimmed.split("\\s+");
                    wordCount += words.length;
                }
            }

            in.close();

            System.out.println("File Name: " + selectedFile.getName());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);
        } else
        {
            System.out.println("No file selected.");
        }
    }
}