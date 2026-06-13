package soal3;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Data Mahasiswa ===");
        System.out.println();

        // Di sini kita langsung tes nampilin data objek Citra Lestari pake format Soal 3
        Mahasiswa mhs3 = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        
        // Panggil method untuk mencetak hasil akhirnya ke konsol
        mhs3.tampilkanInfo();
    }
}