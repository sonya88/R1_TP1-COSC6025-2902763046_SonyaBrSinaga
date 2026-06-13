package Polymorphism;
public class Main {
    public static void main(String[] args) {
        // Membuat objek menggunakan referensi kelas induk (Karyawan) tetapi instansiasi kelas anak (Dosen)
        karyawan dosenData = new Dosen("DSN-001", "Sonyaa", 12, "Data Structures and Algorithm Analysis");

        System.out.println("=== PENGUJIAN POLYMORPHISM ===\n");

        // 1. Menguji Static Binding (Overloading)
        // Compiler tahu method mana yang dipanggil berdasarkan jumlah argumen di parameternya
        dosenData.tambahBonusCuti(2);
        dosenData.tambahBonusCuti(3, "Performa Mengajar Sangat Bagus");
        System.out.println();

        // 2. Menguji Dynamic Binding (Overriding)
        // Meski tipe referensinya Karyawan, yang dijalankan adalah tampilkanProfil() milik Dosen
        dosenData.tampilkanProfil();
    }
}