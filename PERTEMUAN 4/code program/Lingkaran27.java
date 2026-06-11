/**
 * Lingkaran27
 */
 import java.util.Scanner;
 public class Lingkaran27 {

    public static void main(String[] args) {
        Scanner Lingkaran27 = new Scanner(System.in);

        int r;
        double keliling, luas;
        double phi = 3.14;

        System.out.println("masukan jari jari lingkaran: ");
        r=Lingkaran27.nextInt();
        keliling= 2*phi*r;
        luas=phi*r*r;

        System.out.println(keliling);
        System.out.println(luas);
    }
}