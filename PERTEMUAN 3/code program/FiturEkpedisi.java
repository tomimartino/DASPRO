import java.util.Scanner;

public class FiturEkpedisi {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("berapa kalai anda menggunakan jasa");
        int penggunaanJasa = input.nextInt();

        if (penggunaanJasa % 3 == 0){
            System.out.println("selamat anda mendapat diskon 5%");
        }
        else {
            System.out.println("maaf anda belum memenuhi syarat");
        }
    }
}