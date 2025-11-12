import java.util.Scanner;

public class BioskopWithScanner23 { 
    public static void main(String[] args) {
        
        String nama, next;
        int baris, kolom;
        
        Scanner sc = new Scanner(System.in); 

        String[][] penonton = new String[4][2]; 

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = sc.nextLine();

            System.out.print("Masukkan baris: ");
            baris = sc.nextInt();
            
            System.out.print("Masukkan kolom: ");
            kolom = sc.nextInt();
            sc.nextLine(); 

            if (baris >= 1 && baris <= penonton.length && kolom >= 1 && kolom <= penonton[0].length) {
                penonton[baris - 1][kolom - 1] = nama;
                System.out.println("Input berhasil!");
            } else {
                System.out.println("Input baris atau kolom tidak valid! Mohon masukkan antara 1 sampai " + penonton.length + " untuk baris dan 1 sampai " + penonton[0].length + " untuk kolom.");
            }

            System.out.print("Input penonton lainnya? (y/n): ");
            next = sc.nextLine();

            if (next.equalsIgnoreCase("n")) {
                break;
            }
        }
        
        System.out.println("\n--- Data Penonton ---");
        System.out.printf("Baris\tKolom 1\tKolom 2\n");
        for (int i = 0; i < penonton.length; i++) {
            System.out.printf("%d\t%s\t%s\n", (i + 1), penonton[i][0], penonton[i][1]);
        }
    }
}