import java.util.Scanner;

public class Survey {
    public static void main(String[] args) {
        int NilaiKepuasan[][] = new int[10][6],
        TotalNilaiSatuResponden[] = new int[10],
        TotalNilaiSemuaResponden = 0,
        RataRataSatuResponden[] = new int[10], 
        RataRataSemuaResponden = 0,
        TotalNilaiPerPertanyaan[] = new int[NilaiKepuasan[0].length];
        double RataRataPertanyaan[] = new double[NilaiKepuasan[0].length];

        Scanner inpur = new Scanner(System.in);

        for (int i = 0; i < NilaiKepuasan.length; i++) {
            System.out.println("Nilai Kepuasan Pelanggan ke-" + (i + 1));
            System.out.println("1 = Sangat Tidak Puas, 5 = Sangat Puas");
            TotalNilaiSatuResponden[i] = 0;
            RataRataSatuResponden [i] = 0;

            for (int z = 0; z < NilaiKepuasan[0].length;) {
                System.out.println("Seberapa puaskah anda dengan pelayanan staff ke-" + (z + 1) + " kami : ");
                NilaiKepuasan[i][z] = inpur.nextInt();
                if (NilaiKepuasan[i][z] > 5 || NilaiKepuasan[i][z] < 0){
                    System.out.println("Input Anda Invalid, Silahkan Ulangi");
                    continue;
                }
                TotalNilaiSatuResponden[i] += NilaiKepuasan[i][z];
                TotalNilaiPerPertanyaan[z] += NilaiKepuasan[i][z];
                z++;
            }

            RataRataSatuResponden[i] = TotalNilaiSatuResponden[i] / NilaiKepuasan[i].length;
            System.out.println("");

        }

        for (int i = 0; i < RataRataPertanyaan.length; i++) {
            RataRataPertanyaan[i] = TotalNilaiPerPertanyaan[i] / 6;
        }

        for (int i = 0; i < RataRataSatuResponden.length; i++) {
            TotalNilaiSemuaResponden += RataRataSatuResponden[i];
        }

        RataRataSemuaResponden = TotalNilaiSemuaResponden/RataRataSatuResponden.length;

        System.out.println("Hasil Survey : ");

        for (int i = 0; i < NilaiKepuasan.length; i++) {
            System.out.println("nilai yang diberikan responden ke-" + (i + 1));
            for (int z = 0; z < NilaiKepuasan[i].length ; z++) {
                System.out.println("Nilai untuk staff ke-" + (z + 1) + " : " + NilaiKepuasan[i][z]);
            }
            System.out.println("");
        }

        for (int i = 0; i < NilaiKepuasan.length; i++) {
            System.out.println("Rata-Rata Nilai Yang Diberikan Peserta ke-" + (i + 1) +" : " + RataRataSatuResponden[i]);
        }
        for (int i = 0; i < NilaiKepuasan[i].length; i++) {
            System.out.println("Rata-Rata nilai staff ke-" + (i + 1) + " : " + RataRataPertanyaan);
        }
        System.out.println("Rata rata Nilai Keseluruhan : " + RataRataSemuaResponden);
    }
}
