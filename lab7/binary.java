import java.io.*;

public class binary {
    public static void main(String[] args) throws IOException {
        byte[] data1 = {65, 66, 67, 68, 69}; // ABCDE
        byte[] data2 = {65, 66, 77, 68, 69}; // ABMDE (3rd byte different)

        FileOutputStream fos1 = new FileOutputStream("file1.bin");
        fos1.write(data1);
        fos1.close();

        FileOutputStream fos2 = new FileOutputStream("file2.bin");
        fos2.write(data2);
        fos2.close();

        System.out.println("Binary files created.");
    }
}
