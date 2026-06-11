import java.util.Scanner;
public class BioskopWithScanner {
    public static void main(String[] args) {
        Scanner input27 = new Scanner(System.in);
        String [][] penonton = new String[4][2];

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1/2/3): ");

            int menu = input27.nextInt();
            input27.nextLine();

            if (menu == 1) {
                while (true) {
                    System.out.print("Masukan nama: ");
                    String nama = input27.nextLine();
                    System.out.print("Masukan baris: ");
                    int baris = input27.nextInt();
                    System.out.print("Masukan kolom: ");
                    int kolom = input27.nextInt();
                    input27.nextLine();
            
                    if (baris >= 1 && baris <= 4 && kolom >= 1 && kolom <= 2) {
                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Maaf, kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1]);
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.print("Input penonton lainnya? (y/n): ");
                            String next = input27.nextLine();
            
                            if (next.equalsIgnoreCase("n")) {
                                break;
                            }
                        }
                    } else {
                        System.out.println("Baris atau kolom tidak valid. Harap masukkan ulang.");
                    }
                }
                
            
               
            } else if (menu == 2) {
                for (int i = 0; i < penonton.length; i++) {
                    if (penonton[i][0] == null) {
                        System.out.println("Penonton pada baris ke-" + (i + 1) + ": " +"***, ***");
                    }else{
                        System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
                    }
                }                
               
            } else if (menu == 3) {
                System.out.println("Terima kasih! Keluar dari program.");
                System.exit(0);
            } else {
                System.out.println("Menu tidak valid. Silakan pilih menu yang valid.");
            }
        }
    }
}