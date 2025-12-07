import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrLinkList {
    public static void main(String[] args) {
        final int SIZE = 100000; // 1 triệu phần tử
        // ================== ArrayList ==================
        List<Integer> arrayList = new ArrayList<>();

        // Thêm phần tử vào ArrayList
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            arrayList.add(i);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("ArrayList - Them 1 trieu phan tu: " + (endTime - startTime) + " ms");

        // Xóa từng phần tử từ đầu ArrayList
        startTime = System.currentTimeMillis();
        while (!arrayList.isEmpty()) {
            arrayList.remove(0);
        }
        endTime = System.currentTimeMillis();
        System.out.println("ArrayList - Xoa tung phan tu tu dau: " + (endTime - startTime) + " ms");

        // ================== LinkedList ==================
        List<Integer> linkedList = new LinkedList<>();

        // Thêm phần tử vào LinkedList
        startTime = System.currentTimeMillis();
        for (int i = 0; i < SIZE; i++) {
            linkedList.add(i);
        }
        endTime = System.currentTimeMillis();
        System.out.println("LinkedList - Them 1 trieu phan tu: " + (endTime - startTime) + " ms");

        // Xóa từng phần tử từ đầu LinkedList
        startTime = System.currentTimeMillis();
        while (!linkedList.isEmpty()) {
            linkedList.remove(0);
        }
        endTime = System.currentTimeMillis();
        System.out.println("LinkedList - Xoa tung phan tu tu dau: " + (endTime - startTime) + " ms");
    }
}
