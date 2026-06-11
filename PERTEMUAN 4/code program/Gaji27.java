import java.util.Scanner;
public class Gaji27 {
    public static void main(String[] args) {
        Scanner Gaji27 = new Scanner(System.in);

        int  gaji, potGaji, jmlMasuk, jmlTdkMasuk, totGaji;

        System.out.println("masukan gaji anda");
        gaji=Gaji27.nextInt();
        System.out.println("masukan potongan gaji anda");
        potGaji=Gaji27.nextInt();
        System.out.println("masukan jumlah hari masuk kerja anda");
        jmlMasuk=Gaji27.nextInt();
        System.out.println("masukan jumlah hari tidak masuk kerja anda");
        jmlTdkMasuk=Gaji27.nextInt();
        


        totGaji=(gaji*jmlMasuk)-(potGaji*jmlTdkMasuk);

        System.out.println("gaji yang anda terima adalah " + totGaji);
    }
}
