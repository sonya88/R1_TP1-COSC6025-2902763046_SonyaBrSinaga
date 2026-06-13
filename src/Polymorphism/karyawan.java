package Polymorphism;
public class karyawan {
    protected String idKaryawan;
    protected String nama;
    protected int saldoCuti;

    public karyawan(String idKaryawan, String nama, int saldoCutiAwal) {
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        this.saldoCuti = saldoCutiAwal;
    }

    // 1. STATIC BINDING (METHOD OVERLOADING) - Versi reguler (tambah hari biasa)
    public void tambahBonusCuti(int tambahanHari) {
        this.saldoCuti += tambahanHari;
        System.out.println(" HRD: Jatah cuti " + nama + " ditambah " + tambahanHari + " hari.");
    }

    // 2. STATIC BINDING (METHOD OVERLOADING) - Versi reward (ditambah hari + pesan selamat)
    public void tambahBonusCuti(int tambahanHari, String alasanReward) {
        this.saldoCuti += tambahanHari;
        System.out.println(" HRD: Jatah cuti " + nama + " ditambah " + tambahanHari + " hari karena " + alasanReward + ".");
    }

    public void tampilkanProfil() {
        System.out.println("ID Karyawan : " + idKaryawan);
        System.out.println("Nama        : " + nama);
        System.out.println("Sisa Cuti   : " + saldoCuti + " Hari");
    }
}