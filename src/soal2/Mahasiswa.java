package soal2;

public class Mahasiswa {
    // Sesuai prinsip enkapsulasi, variabel ipk sekarang dikunci pake private
    String nama;
    String nim;
    String jurusan;
    private double ipk; 
    // Constructor buat inisialisasi data awal
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }
    // Jalur getter buat ngintip nilai IPK dari luar kelas
    public double getIpk() {
        return ipk;
    }
    // Jalur setter buat ganti nilai IPK dari luar kelas
    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
        }
    }
    // Getter tambahan buat bantu nyari NIM di kelas Main nanti
    public String getNim() {
        return nim;
    }
    // Method logika buat nentuin lulus atau belum lulus
    public String cekKelulusan() {
        if (this.ipk >= 3.00) {
            return "Lulus";
        } else {
            return "Belum Lulus";
        }
    }
    // Cetak info yang udah di-update plus status kelulusannya
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf("IPK: %.2f\n", ipk); // Biar formatnya rapi pake titik desimal
        System.out.println("Status: " + cekKelulusan());
        System.out.println();
    }
}