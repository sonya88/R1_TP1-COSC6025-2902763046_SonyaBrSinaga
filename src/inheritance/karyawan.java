package inheritance;
public class karyawan {
    protected String idKaryawan;
    protected String nama;
    protected int saldoCuti;
    // Constructor Superclass
    public karyawan(String idKaryawan, String nama, int saldoCutiAwal) {
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        this.saldoCuti = saldoCutiAwal;
    }
    // Method umum untuk semua karyawan
    public void tampilkanProfil() {
        System.out.println("ID Karyawan : " + idKaryawan);
        System.out.println("Nama        : " + nama);
        System.out.println("Sisa Cuti   : " + saldoCuti + " Hari");
    }
    public void pengajuanCuti(int jumlahHari) {
        if (jumlahHari <= saldoCuti) {
            saldoCuti -= jumlahHari;
            System.out.println(" Acc: Cuti " + nama + " berhasil diajukan.");
        } else {
            System.out.println("❌ Ditolak: Saldo cuti " + nama + " tidak cukup.");
        }
    }
}