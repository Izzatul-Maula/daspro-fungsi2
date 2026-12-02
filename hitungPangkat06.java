import java.util.Scanner;

public class hitungPangkat06 {

    static int hitungPangkat(int x, int y){
        if (y == 0){
            return (1);
        } else {
            System.out.print(x + "x");
            return (x * hitungPangkat(x, y - 1));
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang ingin dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();
        System.out.print("Deret: ");
        int  hasil = hitungPangkat(bilangan, pangkat);
        System.out.print(" = " + hasil);

    }
}
