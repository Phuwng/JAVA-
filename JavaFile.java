import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class JavaFile {
    public static void main(String[] args) {
        String fileName = "raw.txt";

        // a. Ghi chuỗi "Hello world!" vào file bằng FileOutputStream
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            String data = "Hello world!";
            fos.write(data.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }

        // b. Đọc lại nội dung file bằng FileInputStream và in ra dạng viết hoa
        try (FileInputStream fis = new FileInputStream(fileName)) {
            int ch;
            StringBuilder sb = new StringBuilder();

            while ((ch = fis.read()) != -1) {
                sb.append((char) ch);
            }

            // In ra nội dung viết hoa
            System.out.println(sb.toString().toUpperCase());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
