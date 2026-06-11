import java.util.Scanner;
public class ArrayRataNilai27 {
    public static void main(String[] args) {
        Scanner input27 = new Scanner(System.in);

        System.out.print("Masukan jumlah mahasiswa : ");
        int [] nilaiMhs = new int[input27.nextInt()];
        double total = 0;
        double rata2;
        int counter = 0;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("masukan nilai mahasiswa ke-"+(i+1)+" : ");
            nilaiMhs[i] = input27.nextInt();
        }
        for (int i = 0; i < nilaiMhs.length; i++) {
            total += nilaiMhs[i];
            if (nilaiMhs[i] > 70) {
                counter++;
            }
        }
        
        rata2 = total/nilaiMhs.length;
        System.out.println("rata-rata nilai = "+rata2);
        System.out.println("jumlah mahasiswa yang lulus adalah "+ counter);
    }
}
