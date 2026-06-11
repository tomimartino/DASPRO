import java.util.Scanner;
public class ArrayNilai27 {

    public static void main(String[] args) {
        Scanner input27 = new Scanner(System.in);

        int[] nilaiAkhir = new int[10];

        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("masukkan nilai akhir ke-"+i+" : ");
            nilaiAkhir [i] = input27.nextInt();
        }
        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.println("nilai akhir ke-"+i+" adalah "+nilaiAkhir[i]);
        }
        for (int i = 0; i < nilaiAkhir.length; i++) {
            if (nilaiAkhir[i] < 75){
                System.out.println("mahasiswa ke-"+i+"tidak lulus");
            }else{
                System.out.println("mahasiswa ke-"+i+"lulus");
            }
        }
    }
}