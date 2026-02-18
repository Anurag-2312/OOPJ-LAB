import java.io.*;

class ques5 {
    public static void main(String args[]) throws IOException {
        FileInputStream fin;
        int charCount = 0, wordCount = 0, lineCount = 0;
        boolean isWord = false;
        int ch;

        try {
            fin = new FileInputStream("input.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found");
            return;
        }

        try {
            do {
                ch = fin.read();
                if (ch != -1) {
                    charCount++;

                    if (ch == '\n') {
                        lineCount++;
                    }

                    if (ch == ' ' || ch == '\n' || ch == '\t') {
                        isWord = false;
                    } else if (!isWord) {
                        isWord = true;
                        wordCount++;
                    }
                }
            } while (ch != -1);
        } catch (IOException e) {
            System.out.println("File Error");
        }

        fin.close();

        System.out.println("No. of Characters: " + charCount);
        System.out.println("No. of Words: " + wordCount);
        System.out.println("No. of Lines: " + (lineCount + 1));
    }
}
