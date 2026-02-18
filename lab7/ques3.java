import java.io.*;
import java.util.Scanner;

class ques3 {
    public static void main(String args[]) throws IOException {
        Scanner sc = new Scanner(System.in);
        FileInputStream fin;
        FileOutputStream fout;

        try {
            System.out.print("Enter source file name: ");
            String sourceFile = sc.nextLine();
            System.out.print("Enter destination file name: ");
            String destinationFile = sc.nextLine();

            try {
                fin = new FileInputStream(sourceFile);
            } catch (FileNotFoundException e) {
                System.out.println("File Not Found");
                return;
            }

            try {
                fout = new FileOutputStream(destinationFile);
            } catch (FileNotFoundException e) {
                System.out.println("Error in Opening File");
                return;
            }

            try {
                int i;
                do {
                    i = fin.read();
                    if (i != -1)
                        fout.write(i);
                } while (i != -1);
            } catch (IOException e) {
                System.out.println("File Error");
            }

            fin.close();
            fout.close();
            System.out.println("File Copied Successfully.");
        } catch (IOException e) {
            System.out.println("I/O Error");
        }
        sc.close();
    }
}
