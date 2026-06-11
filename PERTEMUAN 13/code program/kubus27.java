import java.util.Scanner;
public class kubus27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s,L,V;

        System.out.println("Masukkan Sisi");
        s = sc.nextInt();
        
        L=hitungLuas(s);
        System.out.println("Luas Kubus adalah "+L);

        V=hitungVolume(s);
        System.out.println("Volume Kubus adalah " +V);
    }
    static  int hitungLuas (int sisi){
        int Luas = 6*(sisi*sisi);
        return Luas;
    }
    static int hitungVolume(int SISI) {
        int volume = SISI*SISI*SISI;
        return volume;
    }
}
