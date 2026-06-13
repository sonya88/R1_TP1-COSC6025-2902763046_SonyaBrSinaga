package soal3;

public class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    private double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Method buat ngecek status lulus
    public String cekKelulusan() {
        if (this.ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }

    // Method baru sesuai Soal 3 untuk nyari predikat berdasarkan range IPK
    public String hitungPredikat() {
        if (this.ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (this.ipk >= 3.50 && this.ipk < 3.75) {
            return "Sangat Memuaskan";
        } else if (this.ipk >= 3.00 && this.ipk < 3.50) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    // Tampilkan data lengkap + status + predikat kelulusan
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf("IPK: %.2f\n", ipk);
        System.out.println("Status: " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
        System.out.println();
    }
}