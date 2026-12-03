import java.util.Scanner;
public class fungsi06 {
    static int jmlRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            System.out.print("Masukkan angka: " + n + " = ");
            int angka = new Scanner(System.in).nextInt();
            return angka + jmlRekursif(n - 1);
        }

    }

    static int jmlInteratif(int n) {
        int jumlah = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Masukkan angka: " + i + " = ");
            int angka = new Scanner(System.in).nextInt();
            jumlah += angka;
        }
        return jumlah;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        n = sc.nextInt();

        System.out.println("================= FUNGSI REKURSIF VERSI ================");
        int totalRekursif = jmlRekursif(n);
        System.out.println("Hasil penjumlahan secara rekursif: " + totalRekursif);
        System.out.println("================= FUNGSI INTERATIF VERSI ================");   
        int totalInteratif = jmlInteratif(n);
        System.out.println("Hasil penjumlahan secara interatif: " + totalInteratif);
    }
}