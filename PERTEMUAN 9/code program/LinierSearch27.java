import java.util.Scanner;
public class LinierSearch27 {
    public static void main(String[] args) {
        Scanner input27 = new Scanner(System.in);

        System.out.print("masukan jumlah element :");
        int n = input27.nextInt();

        int [] arrayInt = new  int[n];

        for (int i = 0; i < arrayInt.length; i++) {
            System.out.print("masukan nilai array"+(i+1)+" : ");
            arrayInt[i] = input27.nextInt();
        }

        System.out.print("masukan key :");
        int key = input27.nextInt();
        
        int hasil = 0;
        boolean keys = false;

        for (int i = 0; i < arrayInt.length; i++) {
            if (arrayInt[i] == key) {
                hasil = i;
                keys = true;
                break;
            }
                 
        }if (keys) {
            System.out.println("key ada di dalam array pada posisi indeks ke-"+hasil); 
        }else{
            System.out.println("key tidak ditemukan");
        }
    }
}