package inheritance;
//Subclass (Kelas Anak yang Spesifik)
public class Dosen extends karyawan {
 // Menambahkan atribut baru yang spesifik hanya untuk Dosen
 private String mataKuliah;

 // Constructor Subclass
 public Dosen(String idKaryawan, String nama, int saldoCutiAwal, String mataKuliah) {
     // Keyword 'super' wajib digunakan untuk memanggil constructor Superclass
     super(idKaryawan, nama, saldoCutiAwal);
     this.mataKuliah = mataKuliah;
 }

 // Mengembangkan atau memodifikasi (Override) method dari superclass
 @Override
 public void tampilkanProfil() {
     super.tampilkanProfil(); // Memanggil tampilan dasar dari kelas Karyawan
     System.out.println("Mengampu    : " + mataKuliah); // Ditambah info spesifik dosen
 }

 // Menambahkan behaviour baru yang hanya bisa dilakukan oleh Dosen
 public void mengajar() {
     System.out.println(" Dosen " + nama + " sedang mengajar kelas " + mataKuliah + ".");
 }
}