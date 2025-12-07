// interface IStaff {
//     void work();
// }

// interface IStudent {
//     void study();
// }

// abstract class Person {
//     String name;
//     private int age;
//     protected String ID;
//     public String birthDate;

//     public Person(String name, int age, String ID, String birthDate) {
//         this.name = name;
//         this.age = age;
//         this.ID = ID;
//         this.birthDate = birthDate;
//     }

//     public int getAge() {
//         return age;
//     }

//     public void setAge(int age) {
//         this.age = age;
//     }

//     public abstract void showInfo();
// }

// class NEUStudent extends Person implements IStaff, IStudent {
//     protected String studentID;

//     public NEUStudent(String name, int age, String ID, String birthDate, String studentID) {
//         super(name, age, ID, birthDate);
//         this.studentID = studentID;
//     }

//     @Override
//     public void showInfo() {
//         System.out.println("===THÔNG TIN SINH VIÊN===");
//         System.out.println("Tên: " + name);
//         System.out.println("Tuổi: " + getAge());
//         System.out.println("ID: " + ID);
//         System.out.println("Ngày sinh: " + birthDate);
//         System.out.println("Mã sinh viên: " + studentID);
//     }

//     @Override
//     public void work() {
//         System.out.println(name + " đang làm việc.");
//     }

//     @Override
//     public void study() {
//         System.out.println(name + " đang học.");
//     }

// }

// public class OOP {
//     public static void main(String[] args) {
//         NEUStudent s1 = new NEUStudent("Trần Duy Phương", 20, "ID001", "10/07/2005", "11236182");
//         NEUStudent s2 = new NEUStudent("Nguyễn Văn A", 20, "ID002", "18/11/2005", "11236188");

//         s1.showInfo();
//         s1.work();
//         s1.study();

//         System.out.println();

//         s2.showInfo();
//         s2.work();
//         s2.study();

//     }
// }

// import java.util.ArrayList;
// import java.util.LinkedList;
// import java.util.List;

// public class ArrLinkList {
//     public static void main(String[] args) {
//         final int SIZE = 100000; // 1 triệu phần tử
//         // ================== ArrayList ==================
//         List<Integer> arrayList = new ArrayList<>();

//         // Thêm phần tử vào ArrayList
//         long startTime = System.currentTimeMillis();
//         for (int i = 0; i < SIZE; i++) {
//             arrayList.add(i);
//         }
//         long endTime = System.currentTimeMillis();
//         System.out.println("ArrayList - Them 1 trieu phan tu: " + (endTime - startTime) + " ms");

//         // Xóa từng phần tử từ đầu ArrayList
//         startTime = System.currentTimeMillis();
//         while (!arrayList.isEmpty()) {
//             arrayList.remove(0);
//         }
//         endTime = System.currentTimeMillis();
//         System.out.println("ArrayList - Xoa tung phan tu tu dau: " + (endTime - startTime) + " ms");

//         // ================== LinkedList ==================
//         List<Integer> linkedList = new LinkedList<>();

//         // Thêm phần tử vào LinkedList
//         startTime = System.currentTimeMillis();
//         for (int i = 0; i < SIZE; i++) {
//             linkedList.add(i);
//         }
//         endTime = System.currentTimeMillis();
//         System.out.println("LinkedList - Them 1 trieu phan tu: " + (endTime - startTime) + " ms");

//         // Xóa từng phần tử từ đầu LinkedList
//         startTime = System.currentTimeMillis();
//         while (!linkedList.isEmpty()) {
//             linkedList.remove(0);
//         }
//         endTime = System.currentTimeMillis();
//         System.out.println("LinkedList - Xoa tung phan tu tu dau: " + (endTime - startTime) + " ms");
//     }
// }

// import java.io.FileInputStream;
// import java.io.FileOutputStream;
// import java.io.IOException;

// public class JavaFile {
//     public static void main(String[] args) {
//         String fileName = "raw.txt";

//         // a. Ghi chuỗi "Hello world!" vào file bằng FileOutputStream
//         try (FileOutputStream fos = new FileOutputStream(fileName)) {
//             String data = "Hello world!";
//             fos.write(data.getBytes());
//         } catch (IOException e) {
//             e.printStackTrace();
//         }

//         // b. Đọc lại nội dung file bằng FileInputStream và in ra dạng viết hoa
//         try (FileInputStream fis = new FileInputStream(fileName)) {
//             int ch;
//             StringBuilder sb = new StringBuilder();

//             while ((ch = fis.read()) != -1) {
//                 sb.append((char) ch);
//             }

//             // In ra nội dung viết hoa
//             System.out.println(sb.toString().toUpperCase());

//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }

// import java.util.*;

// public class MinMax {
//     public static void main(String[] args) {

//         List<Integer> numbers = Arrays.asList(10, 5, 8, 20, 3, 15, 7, 12);

//         // Tìm số lớn nhất
//         Optional<Integer> maxNumber = numbers.stream().max(Integer::compare);

//         // Tìm số nhỏ nhất
//         Optional<Integer> minNumber = numbers.stream().min(Integer::compare);

//         maxNumber.ifPresent(max -> System.out.println("So lon nhat la: " + max));
//         minNumber.ifPresent(min -> System.out.println("So nho nhat la: " + min));
//     }
// }

// public class twoThread {
//     public static void main(String[] args) {

//         // Thread 1: Tính tổng từ 1 đến 1000
//         Thread t1 = new Thread(() -> {
//             long sum = 0;
//             for (int i = 1; i <= 1000; i++) {
//                 sum += i;
//             }
//             System.out.println("Thread 1 - Tổng của các số từ 1 đến 1000 là: " + sum);
//         });

//         // Thread 2: Tìm số nguyên tố lớn nhất nhỏ hơn 1000
//         Thread t2 = new Thread(() -> {
//             int largestPrime = 0;

//             for (int i = 999; i >= 2; i--) {
//                 if (isPrime(i)) {
//                     largestPrime = i;
//                     break;
//                 }
//             }

//             System.out.println("Thread 2 - Số nguyên tố lớn nhất nhưng nhỏ hơn 1000 là: " + largestPrime);
//         });

//         // Chạy cả 2 thread
//         t1.start();
//         t2.start();
//     }

//     // Hàm kiểm tra số nguyên tố
//     public static boolean isPrime(int n) {
//         if (n < 2)
//             return false;
//         for (int i = 2; i <= Math.sqrt(n); i++) {
//             if (n % i == 0)
//                 return false;
//         }
//         return true;
//     }
// }
