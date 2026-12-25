import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);
        System.out.println("1 — AtomicInteger");
        System.out.println("2 — synchronized");
        System.out.print("Выберите способ: ");

        if (!input.hasNextInt()) {
            System.out.println("Введите 1 или 2");
            return;
        }
        int mode = input.nextInt();
        if (mode != 1 && mode != 2) {
            System.out.println("Введите 1 или 2");
            return;
        }

        InterferenceExample example = new InterferenceExample(mode);
        example.start();
    }
}
