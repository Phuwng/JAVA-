import java.util.*;

public class MinMax {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 5, 8, 20, 3, 15, 7, 12);

        // Tìm số lớn nhất
        Optional<Integer> maxNumber = numbers.stream().max(Integer::compare);

        // Tìm số nhỏ nhất
        Optional<Integer> minNumber = numbers.stream().min(Integer::compare);

        maxNumber.ifPresent(max -> System.out.println("So lon nhat la: " + max));
        minNumber.ifPresent(min -> System.out.println("So nho nhat la: " + min));
    }
}
