package encapsulation;

class karyawan {
    private String idKaryawan;
    private String nama;
    private int saldoCuti;

    // Constructor untuk ngeset data awal karyawan
    public karyawan(String idKaryawan, String nama, int saldoCutiAwal) {
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        
        if (saldoCutiAwal >= 0) {
            this.saldoCuti = saldoCutiAwal;
        } else {
            this.saldoCuti = 0; 
        }
    }

    public String getIdKaryawan() {
        return idKaryawan;
    }

    public String getNama() {
        return nama;
    }

    public int getSaldoCuti() {
        return saldoCuti;
    }

    public void pengajuanCuti(int jumlahHari) {
        System.out.println("--- Proses Pengajuan Cuti " + jumlahHari + " Hari ---");
        
        if (jumlahHari <= 0) {
            System.out.println("Gagal: Jumlah hari cuti yang diajukan gak sesuai!");
        } else if (jumlahHari <= this.saldoCuti) {
            this.saldoCuti -= jumlahHari; // Saldo cuti berkurang otomatis
            System.out.println(" Acc: Cuti berhasil diajukan. Selamat berlibur, " + this.nama + "!");
        } else {
            System.out.println("Ditolak: Jatah cuti kamu gak cukup. Sisa cuti kamu cuma " + this.saldoCuti + " hari.");
        }
    }

    public void tambahBonusCuti(int tambahan) {
        if (tambahan > 0) {
            this.saldoCuti += tambahan;
            System.out.println(" HRD: Jatah cuti " + this.nama + " ditambah " + tambahan + " hari.");
        }
    }
}