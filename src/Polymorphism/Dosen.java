package Polymorphism;
public class Dosen extends karyawan {
    private String mataKuliah;

    public Dosen(String idKaryawan, String nama, int saldoCutiAwal, String mataKuliah) {
        super(idKaryawan, nama, saldoCutiAwal);
        this.mataKuliah = mataKuliah;
    }

    // DYNAMIC BINDING (METHOD OVERRIDING)
    // Menulis ulang method induk dengan nama dan parameter yang persis sama
    @Override
    public void tampilkanProfil() {
        System.out.println("=== PROFIL DOSEN (OVERRIDING) ===");
        System.out.println("ID Pengajar : " + idKaryawan);
        System.out.println("Nama Dosen  : " + nama);
        System.out.println("Sisa Cuti   : " + saldoCuti + " Hari");
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
}