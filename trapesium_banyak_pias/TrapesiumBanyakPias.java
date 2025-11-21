import java.util.Scanner;

public class TrapesiumBanyakPias {

    public static double f(double x) {
        return Math.pow(x, 3);
    }

    public static double integralEksak(double a, double b) {
        return (Math.pow(b, 4) - Math.pow(a, 4)) / 4.0;
    }

    public static double hitungTrapesium(double a, double b, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Jumlah pias harus lebih dari 0.");
        }
        double h = (b - a) / n;
        double jumlah = f(a) + f(b); // f(x0) + f(xn)

        for (int i = 1; i < n; i++) {
            double xi = a + i * h;
            jumlah += 2 * f(xi);
        }

        return (h / 2.0) * jumlah;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Metode Trapesium Banyak Pias ===");
        System.out.println("Fungsi: f(x) = x^3");
        System.out.println();

        System.out.print("Masukkan batas bawah (a): ");
        double a = scanner.nextDouble();

        System.out.print("Masukkan batas atas (b): ");
        double b = scanner.nextDouble();

        System.out.print("Masukkan jumlah pias (n): ");
        int n = scanner.nextInt();

        if (a >= b) {
            System.out.println("Error: Batas bawah harus lebih kecil dari batas atas.");
            return;
        }
        if (n <= 0) {
            System.out.println("Error: Jumlah pias harus bilangan bulat positif.");
            return;
        }

        double hampiran = hitungTrapesium(a, b, n);
        double eksak = integralEksak(a, b);
        double galat = Math.abs(hampiran - eksak);

        System.out.println();
        System.out.printf("Hasil Hampiran   : %.6f%n", hampiran);
        System.out.printf("Nilai Eksak      : %.6f%n", eksak);
        System.out.printf("Galat            : %.6f%n", galat);
        System.out.printf("Jumlah Pias      : %d%n", n);
        System.out.printf("Lebar Pias (h)   : %.6f%n", (b - a) / n);
    }
}