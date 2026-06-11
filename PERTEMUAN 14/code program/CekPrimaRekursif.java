import java.util.Scanner;
public class CekPrimaRekursif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan angka: ");
        int angka = sc.nextInt();
        
        if (cekPrima(angka, angka - 1)) {
            System.out.println(angka + " adalah angka prima.");
        } else {
            System.out.println(angka + " bukan angka prima.");
        }
    }
    static boolean cekPrima(int m, int n){
        if (m <= 1) {
            return false;
        }else if (n == 1) {
            return true;
        }else if (m % n == 0) {
            return false;
        }else {
            return cekPrima(m, n -1);
        }
    }
}
