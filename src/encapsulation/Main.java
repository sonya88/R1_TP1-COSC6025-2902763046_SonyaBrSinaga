package encapsulation;

public class Main {
    public static void main(String[] args) {
        // Ceritanya kita daftarin karyawan baru dengan jatah cuti awal 12 hari
        karyawan karyawan1 = new karyawan("KRY-001", "Sonya Sinaga", 12);

        System.out.println("=== PROFIL KARYAWAN ===");
        System.out.println("ID Karyawan : " + karyawan1.getIdKaryawan());
        System.out.println("Nama        : " + karyawan1.getNama());
        System.out.println("Sisa Cuti   : " + karyawan1.getSaldoCuti() + " Hari");
        System.out.println("=======================\n");

        // karyawan1.saldoCuti = 50; // gak bakal bisa karena saldoCuti itu private!

        // Skenario 1: Ambil cuti yang aman-aman aja
        karyawan1.pengajuanCuti(3);
        System.out.println("Sisa cuti sekarang: " + karyawan1.getSaldoCuti() + " hari\n");

        // Skenario 2: Ngelunjak, ambil cuti langsung banyak banget
        karyawan1.pengajuanCuti(15); 
        System.out.println("Sisa cuti sekarang: " + karyawan1.getSaldoCuti() + " hari\n");

        // Skenario 3: HRD ngasih bonus jatah cuti karena performa bagus
        karyawan1.tambahBonusCuti(5);
        System.out.println("Sisa cuti sekarang: " + karyawan1.getSaldoCuti() + " hari\n");
        
        // Skenario 4: Coba ajukan cuti lagi setelah ditambah bonus
        karyawan1.pengajuanCuti(10);
        System.out.println("Sisa cuti akhir: " + karyawan1.getSaldoCuti() + " hari\n");
    }
}