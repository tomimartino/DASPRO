import java.util.Scanner;
public class HargaBayar27 {
    public static void main(String[] args) {
        Scanner HargaBayar27 = new Scanner(System.in);

        String merkBuku;
        int jmlHalaman, harga, jumlah;
        double dis, total, bayar, jmlDis;
        
        System.out.println("merk buku");
        merkBuku=HargaBayar27.nextLine();
        System.out.println("jumlah halaman");
        jmlHalaman=HargaBayar27.nextInt();
        System.out.println("masukan harga barang yang ingin dibeli");
        harga=HargaBayar27.nextInt();
        System.out.println("masukan jumlah barang yang ingin dibeli");
        jumlah=HargaBayar27.nextInt();
        System.out.println("diskon yang diperoleh");
        dis=HargaBayar27.nextDouble();
        

        total=harga*jumlah;
        jmlDis=total*dis;
        bayar=total-jmlDis;

        System.out.println("merk buku " + merkBuku);
        System.out.println("jumlah halaman " + jmlHalaman );
        System.out.println("diskon yang anda dapatkan adalah " + jmlDis);
        System.out.println("jumlah yang harus dibayar " + bayar);
    }
}
