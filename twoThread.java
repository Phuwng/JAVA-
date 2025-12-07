public class twoThread {
    public static void main(String[] args) {

        // Thread 1: Tính tổng từ 1 đến 1000
        Thread t1 = new Thread(() -> {
            long sum = 0;
            for (int i = 1; i <= 1000; i++) {
                sum += i;
            }
            System.out.println("Thread 1 - Tổng của các số từ 1 đến 1000 là: " + sum);
        });

        // Thread 2: Tìm số nguyên tố lớn nhất nhỏ hơn 1000
        Thread t2 = new Thread(() -> {
            int largestPrime = 0;

            for (int i = 999; i >= 2; i--) {
                if (isPrime(i)) {
                    largestPrime = i;
                    break;
                }
            }

            System.out.println("Thread 2 - Số nguyên tố lớn nhất nhưng nhỏ hơn 1000 là: " + largestPrime);
        });

        // Chạy cả 2 thread
        t1.start();
        t2.start();
    }

    // Hàm kiểm tra số nguyên tố
    public static boolean isPrime(int n) {
        if (n < 2)
            return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
