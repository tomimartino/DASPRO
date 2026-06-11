import java.util.Scanner;
public class DereteDesendingRekursif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan angka: ");
        int angka = sc.nextInt();
        System.out.println(deretDescending(angka));
    }
    static int  deretDescending(int n){
        if (n == 0) {
            return 1;
        }else {
            System.out.println(n +" ");
            return deretDescending(n - 1);
        }
    }
}
