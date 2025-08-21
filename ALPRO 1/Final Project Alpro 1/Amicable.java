import java.util.Scanner;
public class Amicable {
    // Method faktor sejati
    public static void faktorSejati(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                sum += i;
            }
        }
        System.out.print("yang jumlahnya adalah " + sum);
    }

    // Method faktorisasi prima
    public static void faktorisasiPrima(int n) {
        for (int k = 2; k <= n; k++) {
            int exponent = 0;
            while (n % k == 0) {
                n /= k;
                exponent++;
            }
            if (exponent >= 1) {
                System.out.print("(" + k + ")" + "^" + exponent);
            }
        }
    }
    
    // Method jumlah faktor sejati
    public static int d(int n) {
        int jumlah = 0;
        for (int j = 1; j < n; j++) {
            if (n % j == 0) {
                jumlah += j;
            }
        }
        return jumlah;
    }

    // Menentukan bilangan amicable atau tidak
    public static void cekAmicable(int n) {
        int a = n;
        int b = d(a);
        int d_b = d(b);
        if (a != b && d_b == a) {
            System.out.print("Faktor sejati dari " + a + " adalah ");
            faktorSejati(a);
            System.out.print("\nSedangkan faktor sejati dari " + b + " adalah ");
            faktorSejati(b);
            System.out.println("\nDari sini diperoleh bahwa " + a + " adalah bilangan amicable dengan pasangan bilangannya adalah " + b);
            System.out.print("Kemudian, kita juga punya faktorisasi prima dari " + a + " adalah ");
            faktorisasiPrima(a);
            System.out.print("\ndan faktorisasi prima dari " + b + " adalah ");
            faktorisasiPrima(b);
            System.out.println();
        } else {
            System.out.print("Faktor sejati dari " + n + " adalah ");
            faktorSejati(n);

            if (a == b) {
                System.out.println("Akan tetapi, jumlah faktor sejati dari " + a + " sama dengan bilangan itu sendiri, sehingga tidak memenuhi syarat sebagai bilangan amicable.");
            } else {
                System.out.print("\nAkan tetapi faktor sejati dari " + b + " adalah ");
                faktorSejati(b);
                System.out.println("\nDiperoleh d(" + a + ") = " + b + " dan d(" + b + ") = " + d_b + " != " + a + ", sehingga " + a + " bukan bilangan amicable");
                System.out.print("Kemudian, kita punya faktorisasi prima dari " + a + " adalah ");
                faktorisasiPrima(a);
                System.out.print("\ndan faktorisasi prima dari " + b + " adalah ");
                faktorisasiPrima(b);
                System.out.println();
            }

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bilangan : ");
        int bilangan = sc.nextInt();
        cekAmicable(bilangan);
    }
}