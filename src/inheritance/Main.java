package inheritance;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PENGUJIAN INHERITANCE ===");
        
        // Membuat objek dari subclass (Dosen)
        Dosen dosen1 = new Dosen("DSN-001", "Sonya Br Sinaga", 12, "Data Structures and Algorithm Analysis");

        // 1. Dosen bisa memanggil method dari Superclass (Karyawan) secara otomatis
        dosen1.pengajuanCuti(3); 
        System.out.println();

        // 2. Memanggil method tampilkanProfil yang sudah di-override (dimodifikasi)
        dosen1.tampilkanProfil();
        System.out.println();

        // 3. Memanggil method spesifik yang hanya dimiliki oleh Dosen
        dosen1.mengajar();
    }
}