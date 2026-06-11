import java.util.Scanner;
import java.util.Random;
public class Quiz {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);

        char menu='y';
        do{
            int number = random.nextInt(10) + 1;
            boolean success = false;
            do {
                System.out.print("Tebak angka (1-10): ");
                int answer = input.nextInt();
                if (answer > number) {
                    System.out.println("angka yang anda masukan lebih besar");
                }else if (answer < number) {
                    System.out.println("Angka yang anda masukan lebih kecil"); 
                }else{
                    System.out.println("tebakan anda sudah benar");
                }
                input.nextLine();
                success = (answer == number);
            } while(!success);
            System.out.print("Apakah Anda ingin mengulang permainan (Y/y)?");
            menu = input.nextLine().charAt(0);
        } while(menu=='y' || menu=='Y');
    }
}
