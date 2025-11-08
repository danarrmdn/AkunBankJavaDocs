import java.lang.IllegalArgumentException;
import java.lang.RuntimeException;

/**
 * Merepresentasikan sebuah akun bank sederhana. 
 * Kelas ini mengelola saldo akun, mengizinkan operasi setor tunai
 * dan tarik tunai, serta menangani validasi input.
 *
 * @author [Danarusmia Ramdani]
 * @version 1.0
 */
public class AkunBank {

    /**
     * Menyimpan jumlah saldo saat ini di dalam akun.
     * Ini adalah atribut yang akan dimodifikasi oleh metode setor/tarik.
     */
    private double saldo;

    /**
     * Konstruktor untuk membuat instance AkunBank baru.
     *
     * @param saldoAwal Jumlah uang awal yang disetorkan ke akun saat dibuka.
     */
    public AkunBank(double saldoAwal) {
        if (saldoAwal < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoAwal;
        }
    }

    /**
     * Mendapatkan jumlah saldo saat ini dari akun.
     *
     * @return Nilai saldo saat ini dalam bentuk double.
     */
    public double getSaldo() {
        return this.saldo;
    }

    /**
     * Menambahkan sejumlah uang ke dalam saldo akun (setor tunai).
     *
     * @param jumlah Jumlah uang yang akan disetorkan (harus positif).
     * @throws IllegalArgumentException Jika jumlah yang disetor negatif atau nol.
     */
    public void setor(double jumlah) throws IllegalArgumentException {
        if (jumlah <= 0) {
            // Melempar exception jika input tidak valid
            throw new IllegalArgumentException("Jumlah setor harus lebih besar dari nol.");
        }
        this.saldo = this.saldo + jumlah;
        System.out.println("Setor berhasil: " + jumlah + ". Saldo baru: " + this.saldo);
    }

    /**
     * Menarik sejumlah uang dari saldo akun (tarik tunai).
     *
     * @param jumlah Jumlah uang yang akan ditarik (harus positif).
     * @throws IllegalArgumentException Jika jumlah penarikan negatif atau nol.
     * @throws RuntimeException Jika saldo tidak mencukupi untuk penarikan.
     */
    public void tarikTunai(double jumlah) throws IllegalArgumentException, RuntimeException {
        if (jumlah <= 0) {
            // Melempar exception untuk input tidak valid
            throw new IllegalArgumentException("Jumlah penarikan harus lebih besar dari nol.");
        }
        if (jumlah > this.saldo) {
            // Melempar exception untuk kondisi bisnis (saldo kurang)
            throw new RuntimeException("Saldo tidak mencukupi. Saldo saat ini: " + this.saldo);
        }
        this.saldo = this.saldo - jumlah;
        System.out.println("Tarik tunai berhasil: " + jumlah + ". Saldo baru: " + this.saldo);
    }

    /**
     * Metode main untuk mendemonstrasikan fungsionalitas AkunBank
     * dan menguji penanganan exception.
     */
    public static void main(String[] args) {
        System.out.println("Membuat akun dengan saldo awal 100000.0");
        AkunBank akunSaya = new AkunBank(100000.0);

        try {
            // Demo sukses
            akunSaya.setor(50000.0);
            akunSaya.tarikTunai(20000.0);
            
            // Demo gagal (saldo tidak cukup)
            System.out.println("\nMencoba tarik tunai 500000.0 (saldo tidak cukup)...");
            akunSaya.tarikTunai(500000.0);
        } catch (RuntimeException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
        
        try {
            // Demo gagal (input tidak valid)
            System.out.println("\nMencoba setor -10000.0 (input tidak valid)...");
            akunSaya.setor(-10000.0);

        } catch (RuntimeException e) {
            System.err.println("ERROR: " + e.getMessage());
        }

        System.out.println("\nProses demo selesai. Saldo akhir: " + akunSaya.getSaldo());
    }
}