import java.io.*;

class ques4 {
    public static void main(String args[]) throws IOException {
        FileInputStream fin1, fin2;
        int byte1, byte2, position = 0;
        boolean areEqual = true;

        try {
            fin1 = new FileInputStream("file1.bin");
        } catch (FileNotFoundException e) {
            System.out.println("File1 Not Found");
            return;
        }

        try {
            fin2 = new FileInputStream("file2.bin");
        } catch (FileNotFoundException e) {
            System.out.println("File2 Not Found");
            return;
        }

        try {
            do {
                byte1 = fin1.read();
                byte2 = fin2.read();
                position++;
                if (byte1 != byte2) {
                    areEqual = false;
                    System.out.println("Files are not equal: Byte position " + position);
                    break;
                }
            } while (byte1 != -1 && byte2 != -1);

            if (areEqual && fin1.read() == -1 && fin2.read() == -1) {
                System.out.println("Two files are equal.");
            } else if (areEqual) {
                System.out.println("Files are not equal. One file is longer.");
            }
        } catch (IOException e) {
            System.out.println("File Error");
        }

        fin1.close();
        fin2.close();
    }
}
