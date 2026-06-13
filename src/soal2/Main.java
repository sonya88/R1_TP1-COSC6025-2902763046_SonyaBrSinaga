package soal2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Masukin objek ke dalam array sesuai instruksi panduan tugas
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 3.20);

        // Bikin scanner buat nerima ketikan user di konsol
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine();

        System.out.print("Masukkan IPK baru: ");
        double ipkBaru = input.nextDouble();

        boolean ketemu = false;

        // Looping array buat nyari mahasiswa yang NIM-nya cocok
        for (Mahasiswa mhs : daftar) {
            if (mhs.getNim().equals(nimCari)) {
                mhs.setIpk(ipkBaru); // Update IPK-nya lewat jalur setter
                ketemu = true;
                
                System.out.println("Data berhasil diperbarui!\n");
                System.out.println("=== Data Mahasiswa ===");
                mhs.tampilkanInfo(); // Tampilkan ulang data yang berubah
                break;
            }
        }

        if (!ketemu) {
            System.out.println("NIM tidak ditemukan!");
        }

        input.close();
    }
}