package soal1;

public class Mahasiswa {
    // Atribut dasar mahasiswa, tipenya masih public/default dulu sesuai instruksi soal 1
    String nama;
    String nim;
    String jurusan;
    double ipk;

    // Ini constructor buat ngisi data pas objeknya pertama kali dibuat
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Method simpel buat cetak info mahasiswa ke konsol
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("IPK: " + ipk);
        System.out.println(); // Buat ngasih spasi antar mahasiswa
    }
}