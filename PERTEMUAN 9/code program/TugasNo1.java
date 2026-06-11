import java.util.Scanner;
public class TugasNo1 {

    public static void main(String[] args) {
        Scanner input27 = new Scanner(System.in);

        System.out.print("masukan jumlah barang : ");
        int n = input27.nextInt();

        int [] hargaBrg = new int[n];

        
        for (int i = 0; i < hargaBrg.length; i++) {
            System.out.print("masukan harga barang ke-"+(i+1)+" : ");
            hargaBrg[i] = input27.nextInt();
        }
        int max = hargaBrg[0];
        int min = hargaBrg[0];
        
        for (int i = 1; i < n; i++) {
            if (hargaBrg[i] > max) {
                max = hargaBrg[i];
            }
            if (hargaBrg[i] < min) {
                min = hargaBrg[i];
            }
        }

        double total = 0;
        double rata2;

        for (int i = 0; i < n; i++) {
            total += hargaBrg[i];
        }
        
        rata2 = total/n;
        System.out.println("harga tertinggi " + max);
        System.out.println("harga terendah " + min);
        System.out.println("rata-rata harga = "+rata2);

        input27.close();
    }
}
