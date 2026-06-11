import java.util.Scanner;
public class PenjumlahanRekursif {
        static int jumlahKan(int m, int n){
        System.out.print(n);
        if (n >= m)
            return n;
        System.out.print(" + ");
        return n + jumlahKan(m, n + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();
        System.out.println(" = " + jumlahKan(angka, 1));
    }

}
