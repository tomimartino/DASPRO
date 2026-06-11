
public class TerimaKasih_27 {
    public static void UcapanTerimaKasih() {
        System.out.println("Thank you for being the best teacher in the world. \n"+
        "You inspired me a love for a learning and made me feel like i could ask you anything");
    }
    public static void UcapanTambahan(String Ucapan) {
        System.out.println(Ucapan);
    }    
    public static void main(String[] args) {
        String Ucapan = "Terimakasih Pak.. Bu.. Semoga sehat selalu";
        UcapanTambahan(Ucapan);
        //dengan fungsi
        UcapanTerimaKasih();
        // tanpa fungsi
        System.out.println("Thank you for being the best teacher in the world. \n"+
        "You inspired me a love for a learning and made me feel like i could ask you anything");
    }
}