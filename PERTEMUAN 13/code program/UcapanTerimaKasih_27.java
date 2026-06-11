import java.util.Scanner;
public class UcapanTerimaKasih_27 {
    public static String PenerimaUcapan() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tuliskan NAMA orang yang ingin anda beri ucapan :");
        String namaOrang = sc.nextLine();
        sc.close();
        return namaOrang;
    }
    public static void UcapanTerimaKasih() {
        String nama = PenerimaUcapan();
        System.out.println("Thank you " +nama+ " for being the best teacher in the world. \n"+
        "You inspired me a love for a learning and made me feel like i could ask you anything");
    }
    public static void UcapanTambahan(String Ucapan) {
        System.out.println(Ucapan);
    }    
    public static void main(String[] args) {
        UcapanTerimaKasih();
        String Ucapan = "Terimakasih Pak.. Bu.. Semoga sehat selalu";
        UcapanTambahan(Ucapan);
    }
}