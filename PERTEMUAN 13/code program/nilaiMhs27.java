import java.util.Scanner;

public class nilaiMhs27 {
    public static void main(String[] args) {
        data();
        //tampilkanNilai();
    }

    static void data() {
        Scanner input = new Scanner(System.in);

        String[] nama = {"Sari", "Rina", "Yani", "Dwi", "Lusi"};
        String[] minggu = {"Minggu ke 1", "Minggu ke 2", "Minggu ke 3", "Minggu ke 4", "Minggu ke 5", "Minggu ke 6", "Minggu ke 7"};
        String[][] nilai = new String[5][7];
        for (int i = 0; i < nilai.length; i++) {
            System.out.println(nama[i]);
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print(minggu[j] + ": ");
                nilai[i][j] = input.nextLine();
            }
        }
        for (int i = 0; i < nama.length; i++) {
            System.out.println("\n" + nama[i]);
            for (int j = 0; j < minggu.length; j++) {
                System.out.println(minggu[j] + ": " + nilai[i][j]);
            }
        }
    }
    
    //static void tampilkanNilai() {
        //String[] nama = {"Sari", "Rina", "Yani", "Dwi", "Lusi"};
        //String[] minggu = {"Minggu ke 1", "Minggu ke 2", "Minggu ke 3", "Minggu ke 4", "Minggu ke 5", "Minggu ke 6", "Minggu ke 7"};
        //String[][] nilai = new String[5][7];
        //System.out.println("\nSeluruh Nilai Mahasiswa:");
    //}
}
