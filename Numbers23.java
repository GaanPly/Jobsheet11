public class Numbers23 { // Ganti <NoAbsen> dengan nomor absen Anda
    public static void main(String[] args) {
        
        // Langkah 3: Deklarasi dan instansiasi Ragged Array
        
        // 1. Deklarasi array 2 dimensi int dengan 3 baris. 
        // Kolom di baris kedua dimensi dibiarkan kosong ([]) untuk instansiasi terpisah.
        int[][] myNumbers = new int[3][]; 
        
        // 2. Instansiasi baris pertama: 5 kolom
        myNumbers[0] = new int[5]; 
        
        // 3. Instansiasi baris kedua: 3 kolom
        myNumbers[1] = new int[3]; 
        
        // 4. Instansiasi baris ketiga: 1 kolom
        myNumbers[2] = new int[1]; 

        // Tambahan (Optional): Kode untuk menampilkan panjang setiap baris untuk verifikasi
        System.out.println("Panjang Baris 1 (Indeks 0): " + myNumbers[0].length);
        System.out.println("Panjang Baris 2 (Indeks 1): " + myNumbers[1].length);
        System.out.println("Panjang Baris 3 (Indeks 2): " + myNumbers[2].length);
    }
}