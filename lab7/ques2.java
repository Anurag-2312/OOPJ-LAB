import java.io.*;
import java.util.Scanner;

class ques2 {
    public static void main(String args[]) throws IOException {
        int rollNo, marks;
        String name, subject, fileName;
        Scanner sc = new Scanner(System.in);
        FileOutputStream fout;
        FileInputStream fin;
        
        try {
            System.out.print("Enter Roll No: ");
            rollNo = sc.nextInt();
            sc.nextLine(); 
            System.out.print("Enter Name: ");
            name = sc.nextLine();
            System.out.print("Enter Subject: ");
            subject = sc.nextLine();
            System.out.print("Enter Marks: ");
            marks = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter the file name to save details: ");
            fileName = sc.nextLine();

            try {
                fout = new FileOutputStream(fileName);
            } catch (FileNotFoundException e) {
                System.out.println("Error in Opening File");
                return;
            }

            String studentData = rollNo + "," + name + "," + subject + "," + marks + "\n";
            fout.write(studentData.getBytes());
            fout.close();

            try {
                fin = new FileInputStream(fileName);
            } catch (FileNotFoundException e) {
                System.out.println("File Not Found");
                return;
            }

            System.out.println("\nContents of the file:");
            try {
                int i;
                do {
                    i = fin.read();
                    if (i != -1)
                        System.out.print((char) i);
                } while (i != -1);
            } catch (IOException e) {
                System.out.println("File Error");
            }

            fin.close();
        } catch (IOException e) {
            System.out.println("I/O Error");
        }
        sc.close();
    }
}
